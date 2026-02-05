package com.substring.cabcurior.cab_curior_backend.security;

import com.substring.cabcurior.cab_curior_backend.entities.Role;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@Getter
@Setter
public class JwtService {

//    private final SecretKey key;
//    private final long accessTtlSecond;
//    private final long refreshTtlSecond;
//    private final String issuer;
//
//    public JwtService(
//            @Value("${security.jwt.secret}") String secret,
//            @Value("${security.jwt.access-ttl-seconds}") long accessTtlSecond,
//            @Value("${security.jwt.refresh-ttl-seconds}") long refreshTtlSecond,
//            @Value("${security.jwt.issuer}") String issuer) {
//
//        if (secret == null || secret.length() < 64) {
//            throw new IllegalArgumentException("JWT secret must be at least 64 characters");
//        }
//
//        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
//        this.accessTtlSecond = accessTtlSecond;
//        this.refreshTtlSecond = refreshTtlSecond;
//        this.issuer = issuer;
//    }
//
//    // ================= ACCESS TOKEN =================
//    public String generateAccessToken(User user) {
//        Instant now = Instant.now();
//
//        List<String> roles = user.getRoles() == null
//                ? List.of()
//                : user.getRoles().stream()
//                .map(Role::getName)
//                .toList();
//
//        return Jwts.builder()
//                .setId(UUID.randomUUID().toString())
//                .setSubject(user.getId().toString())
//                .setIssuer(issuer)
//                .setIssuedAt(Date.from(now))
//                .setExpiration(Date.from(now.plusSeconds(accessTtlSecond)))
//                .addClaims(Map.of(
//                        "email", user.getEmail(),
//                        "roles", roles,
//                        "typ", "access"
//                ))
//                .signWith(key, SignatureAlgorithm.HS256)
//                .compact();
//    }
//
//    // ================= REFRESH TOKEN =================
//    public String generateRefreshToken(User user, String jti) {
//        Instant now = Instant.now();
//
//        return Jwts.builder()
//                .setId(jti)
//                .setSubject(user.getId().toString())
//                .setIssuer(issuer)
//                .setIssuedAt(Date.from(now))
//                .setExpiration(Date.from(now.plusSeconds(refreshTtlSecond)))
//                .addClaims(Map.of("typ", "refresh"))
//                .signWith(key, SignatureAlgorithm.HS256)
//                .compact();
//    }
//
//    // ================= PARSE TOKEN =================
//    public Jws<Claims> parse(String token) {
//
//            return Jwts.parserBuilder()
//                    .setSigningKey(key)
//                    .build()
//                    .parseClaimsJws(token);
//    }
//
//    public boolean isAccessToken(String token) {
//        Claims c = parse(token).getBody();
//        return "access".equals(c.get("typ", String.class));
//    }
//
//    public boolean isRefreshToken(String token) {
//        Claims c = parse(token).getBody();
//        return "refresh".equals(c.get("typ", String.class));
//    }
//
//    public Long getUserId(String token) {
//        Claims c = parse(token).getBody();
//        return Long.parseLong(c.getSubject());
//    }
//
//    public String getJti(String token) {
//        return parse(token).getBody().getId();
//    }
//
//    public List<String> getRoles(String token){
//        Claims c = parse(token).getBody();
//        return (List<String>) c.get("roles");
//    }
//    public String getEmail(String token){
//        Claims c = parse(token).getBody();
//        return (String) c.get("email");
//    }
//
//}


    private static final String SECRET =
            "myjwtsecretkeymyjwtsecretkeymyjwtsecretkey123";

    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    public String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
}

