package com.example.jwtauth.auth;
import com.example.jwtauth.security.JwtService;
import com.example.jwtauth.user.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final AppUserRepository users; private final PasswordEncoder encoder; private final AuthenticationManager authManager; private final JwtService jwt;
 public AuthController(AppUserRepository users,PasswordEncoder encoder,AuthenticationManager authManager,JwtService jwt){this.users=users;this.encoder=encoder;this.authManager=authManager;this.jwt=jwt;}
 @PostMapping("/register") public ResponseEntity<MessageResponse> register(@Valid @RequestBody RegisterRequest request){
  if(users.existsByUsername(request.username())) return ResponseEntity.status(HttpStatus.CONFLICT).body(new MessageResponse("Username already exists"));
  users.save(new AppUser(request.username(),encoder.encode(request.password()),"USER"));
  return ResponseEntity.status(HttpStatus.CREATED).body(new MessageResponse("User registered successfully"));
 }
 @PostMapping("/login") public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request){
  var authentication=authManager.authenticate(new UsernamePasswordAuthenticationToken(request.username(),request.password()));
  return ResponseEntity.ok(new AuthResponse(jwt.generateToken((UserDetails)authentication.getPrincipal()),"Bearer"));
 }
 public record RegisterRequest(@NotBlank @Size(min=3,max=50) String username,@NotBlank @Size(min=8,max=100) String password){}
 public record LoginRequest(@NotBlank String username,@NotBlank String password){}
 public record AuthResponse(String accessToken,String tokenType){}
 public record MessageResponse(String message){}
}
