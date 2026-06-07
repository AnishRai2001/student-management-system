package com.management.sms.controller;

import com.management.sms.dto.request.AdminLoginRequest;
import com.management.sms.dto.request.StudentLoginRequest;
import com.management.sms.dto.response.ApiResponse;
import com.management.sms.dto.response.AuthResponse;
import com.management.sms.security.JwtService;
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
    private JwtService jwtService;

    @PostMapping("/admin/login")
    public ResponseEntity<ApiResponse<AuthResponse>> adminLogin(@Valid @RequestBody AdminLoginRequest req) {
        AuthResponse response = jwtService.loginAdmin(req.getUsername(), req.getPassword());
        return ResponseEntity.ok(ApiResponse.ok("Login successful!", response));
    }

    @PostMapping("/student/login")
    public ResponseEntity<ApiResponse<AuthResponse>> studentLogin(@Valid @RequestBody StudentLoginRequest req) {
        AuthResponse response = jwtService.loginStudent(req.getStuCode(), req.getDob());
        return ResponseEntity.ok(ApiResponse.ok("Login successful!", response));
    }
}
