package com.fintech.auth_service.controller;

import com.fintech.auth_service.dto.LoginRequest;
import com.fintech.auth_service.dto.LoginResponse;
import com.fintech.auth_service.dto.RegisterRequest;
import com.fintech.auth_service.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest register) {
          return authService.register(register);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

//    @GetMapping("/validate")
//    public String validate(@RequestParam String username) {
//        return "User " + username + " is valid from Auth-Service";
//    }

//which is used to pause the auth service okay
    @GetMapping("/validate")
    public String validate(@RequestParam String username) throws InterruptedException {

        //Thread.sleep(6000);   // 6 seconds delay

        return "User " + username + " is valid from Auth-Service";
    }

//    @GetMapping("/validate")
//    public String validate(@RequestParam String username) {
//
//        throw new RuntimeException("Auth failure simulation");
//    }

}
