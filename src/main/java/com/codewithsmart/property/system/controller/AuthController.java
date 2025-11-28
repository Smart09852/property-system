package com.codewithsmart.property.system.controller;

import com.codewithsmart.property.system.Entity.User;
import com.codewithsmart.property.system.dto.LoginRequest;
import com.codewithsmart.property.system.dto.RegisterRequest;
import com.codewithsmart.property.system.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;

    // REGISTER USER
    @RequestMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
         if (userRepository.findByEmail(request.getEmail()).isPresent()){
             return "Email already exists";
         }


        User user = User.builder().fullName(request.getFullNAme())
                .email(request.getEmail()).password(request.getPassword()).build();
         userRepository.save(user);

         return "Registration successful";
    }

    //LOGIN USER
    @PostMapping("login")
    public Object login(@RequestBody LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail()).orElse(null);

        if (user == null) {
            return "User not found";
        }
        if (! user.getPassword().equals(request.getPassword())) {
               return "Invalid password";
        }

        // Login successful: return user data
        return  user;
    }
}
