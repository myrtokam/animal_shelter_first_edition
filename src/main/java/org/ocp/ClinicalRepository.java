package org.ocp;
import java.util.*;import org.springframework.stereotype.Repository;import org.springframework.jdbc.core.JdbcTemplate;import org.springframework.jdbc.support.GeneratedKeyHolder;import java.sql.Statement;
@Repository public class ClinicalRepository {final JdbcTemplate db;ClinicalRepository(JdbcTemplate d){db=d;} static String slug(String s){return s.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+","_").replaceAll("_$","");} static String col(String s){return "`"+slug(s)+"`";}
    public JdbcTemplate getDb() { return db; }
long allocate(long org,String module){var k=new GeneratedKeyHolder();db.update(c->{var p=c.prepareStatement("INSERT INTO record_ids(org_id,module) VALUES(?,?)",Statement.RETURN_GENERATED_KEYS);p.setLong(1,org);p.setString(2,module);return p;},k);return k.getKey().longValue();}
List<Map<String,Object>> list(long org,String module,List<String> fields){return db.query("SELECT * FROM "+col(module)+" WHERE org_id=? AND archived=FALSE",(r,i)->{Map<String,Object> v=new LinkedHashMap<>();for(String f:fields)v.put(f,r.getString(slug(f)));return Map.of("id",r.getLong("id"),"module",module,"version",r.getInt("version"),"values",v);},org);}
String module(long org,long id){return db.query("SELECT module FROM record_ids WHERE id=? AND org_id=?",(r,i)->r.getString(1),id,org).stream().findFirst().orElse(null);}
}