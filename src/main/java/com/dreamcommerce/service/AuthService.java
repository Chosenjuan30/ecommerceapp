
package com.dreamcommerce.service;

import com.dreamcommerce.dto.AuthRequest;
import com.dreamcommerce.entity.Role;
import com.dreamcommerce.entity.User;
import com.dreamcommerce.repository.UserRepository;
import com.dreamcommerce.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

 private final UserRepository repo;
 private final PasswordEncoder encoder;
 private final JwtUtil jwt;

 public String register(AuthRequest req) {
  User user = User.builder()
   .email(req.getEmail())
   .password(encoder.encode(req.getPassword()))
   .role(Role.CUSTOMER)
   .build();
  repo.save(user);
  return "registered";
 }

 public String login(AuthRequest req) {
  User user = repo.findByEmail(req.getEmail()).orElseThrow();
  if(!encoder.matches(req.getPassword(), user.getPassword()))
   throw new RuntimeException("invalid");

  return jwt.generateToken(user.getEmail());
 }
}
