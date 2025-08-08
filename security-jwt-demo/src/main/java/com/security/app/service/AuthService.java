package com.security.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.security.app.entity.User;
import com.security.app.repository.UserRepository;
//import com.security.app.jwt.JwtService;

import com.security.app.dto.RegisterRequest;
import com.security.app.dto.LoginRequest;
import com.security.app.dto.JwtResponse;



@Service
public class AuthService 
{
    @Autowired 
    private UserRepository userRepository;
    
    @Autowired 
    private PasswordEncoder passwordEncoder;
    
    @Autowired 
    private JwtService jwtService;
    
    @Autowired 
    private AuthenticationManager authenticationManager;

    public void register(RegisterRequest request) 
    {
        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role("ROLE_USER")
                .build();
        userRepository.save(user);
    }

    public JwtResponse login(LoginRequest request)
    {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), 
                		request.getPassword())
        );
        String token = jwtService.generateToken((UserDetails) auth.getPrincipal());
        return new JwtResponse(token);
    }
}
