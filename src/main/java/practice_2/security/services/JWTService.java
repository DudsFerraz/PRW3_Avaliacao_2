package practice_2.security.services;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import com.auth0.jwt.algorithms.Algorithm;

import java.time.Instant;

@Service
public class JWTService {

    @Value("${jwt.secret.key}")
    private String secretKey;
    private final long jwtExpirationTime;

    public JWTService() {
        this.jwtExpirationTime = 3600;
    }

    public String generateToken(UserDetails userDetails) {
        try{
            Algorithm algorithm = Algorithm.HMAC256(secretKey);

            return JWT.create()
                    .withSubject(userDetails.getUsername())
                    .withExpiresAt(generateExpirationInstant())
                    .sign(algorithm);

        }catch (JWTCreationException e) {
            throw new RuntimeException(e);
        }
    }

    public String extractUsername(String token) {
        try{
            Algorithm algorithm = Algorithm.HMAC256(secretKey);
            JWTVerifier verifier = JWT.require(algorithm).build();

            return verifier.verify(token).getSubject();
        }catch (JWTVerificationException e){
            throw new RuntimeException(e);
        }
    }

    private Instant generateExpirationInstant() {
        return Instant.now().plusSeconds(jwtExpirationTime);
    }
}
