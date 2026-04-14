
package com.dreamcommerce.controller;

import com.dreamcommerce.dto.AuthRequest;
import com.dreamcommerce.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

 private final AuthService service;

 @PostMapping("/register")
 public String register(@RequestBody AuthRequest req){
  return service.register(req);
 }

 @PostMapping("/login")
 public String login(@RequestBody AuthRequest req){
  return service.login(req);
 }
}
