package com.example.movieBookingApplication.Service;

import com.example.movieBookingApplication.DTO.LoginRequestDTO;
import com.example.movieBookingApplication.DTO.LoginResponseDTO;
import com.example.movieBookingApplication.DTO.RegisterRequestDTO;
import com.example.movieBookingApplication.Entity.User;
import com.example.movieBookingApplication.Exception.ApiException;
import com.example.movieBookingApplication.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    public User registerNormalUser(RegisterRequestDTO registerRequestDTO) {
        if(userRepository.findByUsername(registerRequestDTO.getUsername()).isPresent()){
            throw ApiException.conflict("Username already exists");
        }
        Set<String> roles = new HashSet<>();
        roles.add("ROLE_USER");

        User user = new User();
        user.setUsername(registerRequestDTO.getUsername());
        user.setEmail(registerRequestDTO.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
        user.setRoles(roles);

        return userRepository.save(user);
    }

    public User registerAdminUser(RegisterRequestDTO registerRequestDTO) {
        if(userRepository.findByUsername(registerRequestDTO.getUsername()).isPresent()){
            throw ApiException.conflict("Username already exists");
        }
        if (userRepository.existsByEmail(registerRequestDTO.getEmail())) {
            throw ApiException.conflict("Email already registered");
        }
        Set<String> roles = new HashSet<>();
        roles.add("ROLE_USER");
        roles.add("ROLE_ADMIN");

        User user = new User();
        user.setUsername(registerRequestDTO.getUsername());
        user.setEmail(registerRequestDTO.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
        user.setRoles(roles);

        return userRepository.save(user);
    }

    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        User user = userRepository.findByUsername(loginRequestDTO.getUsername()).orElseThrow(()-> ApiException.unauthorized("Wrong username or password."));

        authenticationManager.authenticate(
               new UsernamePasswordAuthenticationToken(
                       loginRequestDTO.getUsername(),
                       loginRequestDTO.getPassword()
               )
        );
        String token = jwtService.generateToken(user);
        return LoginResponseDTO.builder().jwtToken(token).username(user.getUsername()).
                role(user.getRoles().toString()).build();
    }
}
