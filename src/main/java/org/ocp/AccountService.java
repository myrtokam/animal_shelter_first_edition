package org.ocp;
import java.util.*;import org.springframework.stereotype.Service;import org.springframework.jdbc.core.JdbcTemplate;import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.boot.ApplicationRunner;import org.springframework.context.annotation.Bean;import org.springframework.transaction.annotation.Transactional;import org.springframework.web.server.ResponseStatusException;import org.springframework.http.HttpStatus;
@Service public class AccountService {final JdbcTemplate db;final PasswordEncoder enc;AccountService(JdbcTemplate d,PasswordEncoder e){db=d;enc=e;}
    public boolean matchesPassword(String raw, String encoded) { return enc.matches(raw, encoded); }
    public String encodePassword(String raw) { return enc.encode(raw); }
    public JdbcTemplate getDb() { return db; }
record Account(long id,long org,String email,String role,boolean active,String password){}
Account byEmail(String email){return db.query("SELECT * FROM users WHERE email=?",(r,i)->new Account(r.getLong("id"),r.getLong("org_id"),r.getString("email"),r.getString("role"),r.getBoolean("active"),r.getString("password")),email).stream().findFirst().orElse(null);}
Account require(String email){Account a=byEmail(email);if(a==null||!a.active())throw new ResponseStatusException(HttpStatus.FORBIDDEN);return a;}
void admin(Account a){if(!a.role().equals("admin"))throw new ResponseStatusException(HttpStatus.FORBIDDEN);}
void audit(Account a,String action,String target){db.update("INSERT INTO audit(org_id,user_id,action,target) VALUES(?,?,?,?)",a.org(),a.id(),action,target);}
@Transactional public void register(String name,String type,String email,String password){
if(name==null||name.isBlank()||name.length()>200||!List.of("clinic","shelter","farm","other").contains(type)||email==null||email.length()>254||!email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")||password==null||password.length()<12||password.getBytes(java.nio.charset.StandardCharsets.UTF_8).length>72)throw ClinicalService.bad();
if(!Boolean.parseBoolean(System.getenv().getOrDefault("OCP_REGISTRATION_ENABLED","false")))throw new ResponseStatusException(HttpStatus.FORBIDDEN);
var key=new org.springframework.jdbc.support.GeneratedKeyHolder();
db.update(con->{var st=con.prepareStatement("INSERT INTO organizations(name,type) VALUES(?,?)",java.sql.Statement.RETURN_GENERATED_KEYS);st.setString(1,name.trim());st.setString(2,type);return st;},key);
long org=Objects.requireNonNull(key.getKey()).longValue();
try{db.update("INSERT INTO users(org_id,email,password,role) VALUES(?,?,?,'admin')",org,email.trim().toLowerCase(Locale.ROOT),enc.encode(password));}catch(org.springframework.dao.DuplicateKeyException e){throw new ResponseStatusException(HttpStatus.CONFLICT);}
}
@Bean ApplicationRunner seed(){return args->{if(db.queryForObject("SELECT COUNT(*) FROM users",Integer.class)==0){String email=System.getenv("OCP_ADMIN_EMAIL"),pass=System.getenv("OCP_ADMIN_PASSWORD");if(email==null||pass==null||pass.length()<12||pass.getBytes(java.nio.charset.StandardCharsets.UTF_8).length>72)throw new IllegalStateException("Set admin email and password (12–72 bytes)");db.update("INSERT INTO organizations(id,name) VALUES(1,'OCP Clinic') ON DUPLICATE KEY UPDATE id=id");db.update("INSERT INTO users(org_id,email,password,role) VALUES(1,?,?,'admin')",email.toLowerCase(Locale.ROOT),enc.encode(pass));}};}
}