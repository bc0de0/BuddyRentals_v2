package com.kunalgupte.buddyrentals.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * JWT Utility class for BuddyRentals demo.
 * Responsibilities:
 * 1. Generate JWT tokens for authenticated users
 * 2. Extract username or claims from JWT
 * 3. Validate token expiration and signature
 */
@Component
public class JwtUtil {

    // Secret key for signing JWTs. In production, store securely (env/keystore)
    private final Key secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    /**
     * Generate JWT token for a given UserDetails
     */
    public String generateToken(@Lazy UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        // Add roles or extra claims if needed
        claims.put("roles", userDetails.getAuthorities());

        return createToken(claims, userDetails.getUsername());
    }

    /**
     * Create JWT token with claims, subject (username), issuedAt, expiration, and signature
     */
    private String createToken(Map<String, Object> claims, String subject) {
        Date now = new Date();
        // Token validity (e.g., 1 hour)
        long jwtExpirationMs = 60 * 60 * 1000;
        Date expiryDate = new Date(now.getTime() + jwtExpirationMs);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)       // username
                .setIssuedAt(now)          // token creation time
                .setExpiration(expiryDate) // token expiry
                .signWith(secretKey)       // sign with HS256 key
                .compact();
    }

    /**
     * Extract username (subject) from token
     */
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    /**
     * Extract any claim using a resolver function
     */
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    /**
     * Validate token: username matches and token not expired
     */
    public boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    /**
     * Check if token is expired
     */
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    /**
     * Extract expiration date from token
     */
    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    /**
     * Extract all claims from token
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}

