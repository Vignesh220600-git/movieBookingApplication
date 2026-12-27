package com.example.movieBookingApplication.Controller;

import com.example.movieBookingApplication.DTO.LoginRequestDTO;
import com.example.movieBookingApplication.DTO.LoginResponseDTO;
import com.example.movieBookingApplication.DTO.RegisterRequestDTO;
import com.example.movieBookingApplication.Entity.User;
import com.example.movieBookingApplication.Service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<User> registerNormalUser(@Valid   @RequestBody RegisterRequestDTO registerRequestDTO){
        return ResponseEntity.ok(authService.registerNormalUser(registerRequestDTO));
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO loginRequestDTO){
        return ResponseEntity.ok(authService.login(loginRequestDTO));
    }
}
