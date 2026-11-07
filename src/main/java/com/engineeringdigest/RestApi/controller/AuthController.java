package com.engineeringdigest.RestApi.controller;

import com.engineeringdigest.RestApi.dto.AuthRequest;
import com.engineeringdigest.RestApi.service.CustomUserDetailsService;
import com.engineeringdigest.RestApi.service.JwtService;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
  private final CustomUserDetailsService customUserDetailsService;
  private final JwtService jwtService;
  private final AuthenticationManager authenticationManager;

  public ResponseEntity<Map<String, String>> logIn(@RequestBody AuthRequest authRequest) {
    log.info("Logging attempt for user {}", authRequest.getUsername());

    Authentication authenticate =
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                authRequest.getUsername(), authRequest.getPassword()));

    UserDetails userDetails = (UserDetails) authenticate.getPrincipal();
    String token = jwtService.generateToken(userDetails);
    log.info("Logged in as {}", userDetails.getUsername());
    return ResponseEntity.ok(Map.of("token", token));
  }
}
