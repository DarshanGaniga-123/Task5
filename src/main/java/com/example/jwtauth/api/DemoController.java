package com.example.jwtauth.api;
import java.util.Map;
import org.springframework.web.bind.annotation.*;
@RestController
public class DemoController {
 @GetMapping("/api/public/hello") public Map<String,String> publicHello(){return Map.of("message","Hello! This endpoint is public.");}
 @GetMapping("/api/user/profile") public Map<String,String> userProfile(){return Map.of("message","You are authenticated and have USER or ADMIN role.");}
 @GetMapping("/api/admin/dashboard") public Map<String,String> adminDashboard(){return Map.of("message","Welcome to the ADMIN dashboard.");}
}
