package com.jwtstudy.jwt_oauth.controller;

import com.jwtstudy.jwt_oauth.dto.LoginRequestDto;
import com.jwtstudy.jwt_oauth.dto.LoginResponseDto;
import com.jwtstudy.jwt_oauth.dto.RegisterRequestDto;
import com.jwtstudy.jwt_oauth.dto.UserInfoResponseDto;
import com.jwtstudy.jwt_oauth.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/auth/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequestDto request) {
        userService.register(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .build();
    }

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDto request){
        LoginResponseDto response = userService.login(request);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    @GetMapping("/user/userInfo")
    public ResponseEntity<?> userInfo(@AuthenticationPrincipal Long userId) {
        UserInfoResponseDto response = userService.getUserInfo(userId);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }

    @PostMapping("/auth/logout")
    public ResponseEntity<?> logout(@AuthenticationPrincipal Long userId) {
        userService.logout(userId);
        return ResponseEntity
                .status(HttpStatus.OK)
                .build();
    }

}
