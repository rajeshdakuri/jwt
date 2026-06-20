package com.example.jwt.Sercive;


import com.example.jwt.Entity.UserTest;
import com.example.jwt.Repository.UserRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.Optional;

@Service
public class JwtService {
    @Autowired
    private UserRepository userRepository;

    private final String SECRETKEY = "0f1f2aa753f84e73683d589117aa9ad81567ed0798c5e308b8f557f013ec4610";

    /**
     * receives username upon succesfull authentication fetches roles
     * corresponding to that username from db and based on that it will generate token
     * with secret key
     * @param name
     * @return
     */
    public Object generateToken(String name) {
        Optional<UserTest> u = userRepository.findByName(name);
        return u.map(userTest -> Jwts.builder()
                .claim("role", userTest.getRole())
                .subject(name)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 30))
                .signWith(getkey(), SignatureAlgorithm.HS256).compact()).orElse(null);
    }

    private Key getkey() {
        byte[] keyByte = Decoders.BASE64URL.decode(SECRETKEY);
        return Keys.hmacShaKeyFor(keyByte);
    }

    public String validateAndExtractName(String token) {
        return validateAndExtractClaims(token).getSubject();

    }

    public String extractRole(String token) {
        return validateAndExtractClaims(token).get("role").toString();
    }

    /**
     * token is validated by using secret key
     * parseclaimsjws - verifies token checks signature expiry
     * @param token
     * @return
     */
    private Claims validateAndExtractClaims(String token) {
        return Jwts.parser()
                .setSigningKey(getkey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
