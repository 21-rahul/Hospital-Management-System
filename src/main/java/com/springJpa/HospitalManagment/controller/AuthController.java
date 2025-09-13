package com.springJpa.HospitalManagment.controller;

import com.springJpa.HospitalManagment.dto.LoginRequestDto;
import com.springJpa.HospitalManagment.dto.LoginResponseDto;
import com.springJpa.HospitalManagment.dto.SignupResponseDto;
import com.springJpa.HospitalManagment.security.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto){
        return  ResponseEntity.ok(authService.login(loginRequestDto));
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto> signup(@RequestBody LoginRequestDto signupRequestDto){
        return  ResponseEntity.ok(authService.signup(signupRequestDto));
    }
}
