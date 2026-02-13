package AVilchis.ProgramacionNCapasNoviembre25.Components;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {
    private Key claveSecreta = Keys.hmacShaKeyFor("avengers203pokemoncharmander2026securekey".getBytes());
    
    public String generateToken(String email){
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+360000))
                .signWith(claveSecreta)
                .compact();
    }
    
    public String extractUsername(String token){
        return Jwts.parser()
                .setSigningKey(claveSecreta)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}
