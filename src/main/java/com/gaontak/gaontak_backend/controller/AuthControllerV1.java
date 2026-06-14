package com.gaontak.gaontak_backend.controller;

import com.gaontak.gaontak_backend.dto.LoginRequest;
import com.gaontak.gaontak_backend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/gaontak/v1/auth")
public class AuthControllerV1 {

    private final AuthService service;

    public AuthControllerV1(AuthService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public String login(@RequestBody @Valid LoginRequest request) {
        return service.login(request);
    }
}
