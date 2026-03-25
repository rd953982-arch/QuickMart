package com.mart.controller;

import com.mart.dto.*;
import com.mart.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")

public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
		super();
		this.authService = authService;
	}

	// STEP 1 — Email daalo, OTP bhejo
    // POST /api/auth/send-otp
    @PostMapping("/send-otp")
    public ResponseEntity<?> sendOtp(
            @Valid @RequestBody SendOtpRequest req) {
        return ResponseEntity.ok(
            authService.sendOtp(req));
    }

    // STEP 2 — OTP verify karo, token lo
    // POST /api/auth/verify-otp
    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(
            @Valid @RequestBody VerifyOtpRequest req) {
        return ResponseEntity.ok(
            authService.verifyOtp(req));
    }

    // STEP 3 — OTP dobara bhejo
    // POST /api/auth/resend-otp
    @PostMapping("/resend-otp")
    public ResponseEntity<?> resendOtp(
            @Valid @RequestBody SendOtpRequest req) {
        return ResponseEntity.ok(
            authService.resendOtp(req));
    }

    // STEP 4 — Naye user ka profile complete karo
    // POST /api/auth/complete-profile
    @PostMapping("/complete-profile")
    public ResponseEntity<?> completeProfile(
            @AuthenticationPrincipal String email,
            @RequestParam String fullName,
            @RequestParam(required = false) String phone) {
        return ResponseEntity.ok(
            authService.updateProfile(email, fullName, phone));
    }
}