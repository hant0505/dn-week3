package com.example.week4;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController @RequestMapping("/auth")
public class AuthController {
  @Autowired UserRepository repo;
  @Autowired PasswordEncoder encoder;
  @Autowired JwtUtils jwt;

  @PostMapping("/register")
  public String reg(@RequestBody User u){
    u.setPassword(encoder.encode(u.getPassword()));
    u.setRole("ROLE_USER");
    repo.save(u);
    return "ok";
  }

  @PostMapping("/login")
  public Map<String,String> login(@RequestBody User u){
    // Tìm user trong database
    User db = repo.findByUsername(u.getUsername())
                 .orElseThrow(() -> new RuntimeException("User not found"));
    
    // Kiểm tra password
    if(encoder.matches(u.getPassword(), db.getPassword())){
      String token = jwt.generateToken(db.getUsername(), db.getRole());
      return Map.of("token", token);
    }
    throw new RuntimeException("Invalid password");
  }
}
