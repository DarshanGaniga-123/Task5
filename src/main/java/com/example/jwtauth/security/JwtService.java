package com.example.jwtauth.security;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
@Service
public class JwtService {
 private final SecretKey key;
 private final long expirationMs;
 public JwtService(@Value("${app.jwt.secret}") String secret,@Value("${app.jwt.expiration-ms:3600000}") long expirationMs){
  this.key=Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)); this.expirationMs=expirationMs;
 }
 public String generateToken(UserDetails user){
  Date now=new Date();
  return Jwts.builder().subject(user.getUsername()).issuedAt(now).expiration(new Date(now.getTime()+expirationMs)).signWith(key).compact();
 }
 public String extractUsername(String token){return parse(token).getPayload().getSubject();}
 public boolean isTokenValid(String token,UserDetails user){
  try { var claims=parse(token).getPayload(); return claims.getSubject().equals(user.getUsername()) && claims.getExpiration().after(new Date()); }
  catch(JwtException|IllegalArgumentException ex){return false;}
 }
 private Jws<Claims> parse(String token){return Jwts.parser().verifyWith(key).build().parseSignedClaims(token);}
}
