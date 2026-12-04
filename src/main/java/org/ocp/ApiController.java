package org.ocp;
import java.util.*;import java.security.Principal;import jakarta.servlet.http.*;import org.springframework.web.bind.annotation.*;import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;import org.springframework.security.core.context.SecurityContextHolder;import org.springframework.security.web.context.HttpSessionSecurityContextRepository;import org.springframework.security.web.csrf.CsrfToken;import org.springframework.web.server.ResponseStatusException;import org.springframework.http.HttpStatus;import org.springframework.transaction.annotation.Transactional;
@RestController @RequestMapping("/api") public class ApiController {final AccountService a;final ClinicalService c;final LoginRateLimiter limiter;
ApiController(AccountService a,ClinicalService c,LoginRateLimiter limiter){
    this.a=a;
    this.c=c;
    this.limiter=limiter;
} AccountService.Account user(Principal p){return a.require(p.getName());} Map<String,Object> profile(AccountService.Account u,CsrfToken t){return Map.of("email",u.email(),"role",u.role(),"csrf",t.getToken());}
@PostMapping("/register") Map<String,Boolean> register(@RequestBody Map<String,String> b){a.register(b.get("name"),b.get("type"),b.get("email"),b.get("password"));return Map.of("ok",true);}
@GetMapping("/organization") Object organization(Principal p){return a.getDb().queryForMap("SELECT name,type FROM organizations WHERE id=?",user(p).org());}
@GetMapping("/csrf") Map<String,String> csrf(CsrfToken t){return Map.of("csrf",t.getToken());}

@PostMapping("/login")
Map<String,Object> login(
    @RequestBody Map<String,String> b,
    HttpServletRequest req,
    HttpServletResponse res,
    CsrfToken t
){
    String email = b.getOrDefault("email","");
    String password = b.getOrDefault("password","");

    if(email == null || password == null ||
       email.length() > 254 || password.length() > 256){
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
    }

    email = email.trim().toLowerCase(Locale.ROOT);

    limiter.check(email, req.getRemoteAddr());

    var u = a.byEmail(email);

    if(u == null || !u.active() ||
       !a.matchesPassword(password,u.password())){
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
    }

    req.getSession().invalidate();
    req.getSession(true);

    var ctx = SecurityContextHolder.createEmptyContext();

    ctx.setAuthentication(
        UsernamePasswordAuthenticationToken.authenticated(
            u.email(),null,List.of()
        )
    );

    SecurityContextHolder.setContext(ctx);

    new HttpSessionSecurityContextRepository()
        .saveContext(ctx,req,res);

    var repository = new org.springframework.security.web.csrf.HttpSessionCsrfTokenRepository();

    var freshToken = repository.generateToken(req);
    repository.saveToken(freshToken,req,res);

    limiter.success(email);
    a.audit(u,"LOGIN","session");

    var handler = new org.springframework.security.web.csrf.XorCsrfTokenRequestAttributeHandler();

    handler.handle(req,res,()->freshToken);

    var maskedToken = (CsrfToken) req.getAttribute(
        CsrfToken.class.getName()
    );

    return profile(u,maskedToken);
}

@GetMapping("/me") Map<String,Object> me(Principal p,CsrfToken t){return profile(user(p),t);}
@PostMapping("/logout") Map<String,Boolean> logout(HttpServletRequest req){req.getSession().invalidate();SecurityContextHolder.clearContext();return Map.of("ok",true);}
@GetMapping("/modules") Object modules(Principal p){user(p);return c.getModules();}
@GetMapping("/records") Object records(Principal p){return c.list(user(p));}
@PostMapping("/records") Object create(Principal p,@RequestBody ClinicalService.Input b){return Map.of("id",c.save(user(p),null,b));}
@PutMapping("/records/{id}") Object update(Principal p,@PathVariable long id,@RequestBody ClinicalService.Input b){return Map.of("id",c.save(user(p),id,b));}
@DeleteMapping("/records/{id}") Object archive(Principal p,@PathVariable long id,@RequestBody Map<String,Integer> b){c.archive(user(p),id,b.getOrDefault("version",0));return Map.of("ok",true);}
@GetMapping("/users") Object users(Principal p){var u=user(p);a.admin(u);return a.getDb().queryForList("SELECT id,email,role,active FROM users WHERE org_id=?",u.org());}
@PostMapping("/users") @Transactional Object createUser(Principal p,@RequestBody Map<String,String> b){var u=user(p);a.admin(u);String email=b.getOrDefault("email","").toLowerCase(Locale.ROOT),pass=b.getOrDefault("password",""),role=b.getOrDefault("role","");if(!email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")||email.length()>254||pass.length()<12||pass.getBytes(java.nio.charset.StandardCharsets.UTF_8).length>72||!List.of("admin","clinician","viewer").contains(role))throw ClinicalService.bad();try {a.getDb().update("INSERT INTO users(org_id,email,password,role) VALUES(?,?,?,?)",u.org(),email,a.encodePassword(pass),role);} catch (org.springframework.dao.DuplicateKeyException e) { throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already exists"); }a.audit(u,"CREATE_USER",email);return Map.of("ok",true);}
@PatchMapping("/users/{id}") @Transactional Object changeUser(Principal p,@PathVariable long id,@RequestBody Map<String,Object> b){var u=user(p);a.admin(u);if(id==u.id()||!List.of("admin","clinician","viewer").contains(b.get("role"))||!(b.get("active") instanceof Boolean))throw ClinicalService.bad();if(a.getDb().update("UPDATE users SET role=?,active=? WHERE id=? AND org_id=?",b.get("role"),b.get("active"),id,u.org())!=1)throw new ResponseStatusException(HttpStatus.NOT_FOUND);a.audit(u,"UPDATE_USER",Long.toString(id));return Map.of("ok",true);}
@GetMapping("/audit") Object audit(Principal p){var u=user(p);a.admin(u);return a.getDb().queryForList("SELECT created_at,user_id,action,target FROM audit WHERE org_id=? ORDER BY id DESC LIMIT 1000",u.org());}
}