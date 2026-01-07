package com._Angel.UnityBE.Config.Utils;

import java.util.Date;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com._Angel.UnityBE.Features.Users.UserEntity;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtils {

    @Value("${JWT.KEY}")
    private String JwtKey;

    @Value("${JWT.EXPIRATION}")
    private String JwtExpiration;

    public String CreateToken(UserEntity entity) {
        return Jwts.builder()
                .subject(entity.getId().toString())
                .claim("id", entity.getId())
                .claim("email", entity.getEmail())
                .claim("roles", entity.getRoles())
                .expiration(new Date(System.currentTimeMillis()+1000*60*30))
                .signWith(GenerateKey())
                .compact();
    }

    public SecretKey GenerateKey() {
        byte[] keybytes = Decoders.BASE64.decode(JwtKey);
        return Keys.hmacShaKeyFor(keybytes);
    }

    private Claims ExtractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(GenerateKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = ExtractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public Date ExtractDateExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public String ExtractUserId(String token){
        return extractClaim(token, Claims::getSubject);
    }

    public Boolean isTokenExpired(String token){
        return ExtractDateExpiration(token).before(new Date());
    }

    public Boolean validateToken(String token, UserEntity entity){
        final Long id = Long.parseLong(ExtractUserId(token));
        return (id.equals(entity.getId()) && !isTokenExpired(token));
    }
}
