package com.example.jwtauth.security;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import static org.junit.jupiter.api.Assertions.*;
class JwtServiceTest {
 @Test void generatesAndValidatesToken(){
  var service=new JwtService("change-this-demo-secret-key-to-a-long-32-byte-minimum-secret",3600000);
  var user=User.withUsername("darshan").password("encoded").roles("USER").build();
  String token=service.generateToken(user);
  assertEquals("darshan",service.extractUsername(token));
  assertTrue(service.isTokenValid(token,user));
 }
 @Test void rejectsTokenForDifferentUser(){
  var service=new JwtService("change-this-demo-secret-key-to-a-long-32-byte-minimum-secret",3600000);
  var user=User.withUsername("darshan").password("encoded").roles("USER").build();
  var other=User.withUsername("other").password("encoded").roles("USER").build();
  assertFalse(service.isTokenValid(service.generateToken(user),other));
 }
}
