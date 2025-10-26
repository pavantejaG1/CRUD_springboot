package com.pavan.projectCRUD.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import com.pavan.projectCRUD.exception.APIException;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtTokenProvider {

    /* 512-bit (64-byte) key – keep it externalised in production */
    private static final SecretKey KEY = Keys.secretKeyFor(SignatureAlgorithm.HS512);
    private static final long EXPIRATION = 3_600_000; // 1 h

    public String generateToken(Authentication authentication) {
        String email = authentication.getName();
        Date now = new Date();
        Date expiry = new Date(now.getTime() + EXPIRATION);

        return Jwts.builder()
                   .setSubject(email)
                   .setIssuedAt(now)
                   .setExpiration(expiry)
                   .signWith(KEY)          // 512-bit safe key
                   .compact();
    }

    public String getEmailFromToken(String token) {
        return Jwts.parser()
                   .verifyWith(KEY)
                   .build()
                   .parseSignedClaims(token)
                   .getPayload()
                   .getSubject();
    }
    
    public boolean validateToken(String token) {
    	try {
    		Jwts.parser()
            .verifyWith(KEY)
            .build()
            .parseSignedClaims(token)
            .getPayload()
            .getSubject();
    		return true;
    	}
    	catch(Exception e) {
    		throw new APIException("Token issue : "+e.getMessage());
    	}
    }
}