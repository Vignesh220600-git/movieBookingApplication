package com.example.movieBookingApplication.Controller;

import com.example.movieBookingApplication.DTO.RegisterRequestDTO;
import com.example.movieBookingApplication.Entity.User;
import com.example.movieBookingApplication.Service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    @Autowired
    private AuthService authService;

    @PostMapping("/register-admin")
    public ResponseEntity<User> registerAdminUser(@Valid @RequestBody RegisterRequestDTO registerRequestDTO){
        return ResponseEntity.ok(authService.registerAdminUser(registerRequestDTO));
    }
}
