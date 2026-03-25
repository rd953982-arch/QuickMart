package com.mart.service;

import com.mart.dto.*;
import com.mart.model.User;
import com.mart.repository.UserRepository;
import com.mart.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Random;

@Service

public class AuthService {

    private final UserRepository userRepository;
    private final EmailService   emailService;
    private final JwtUtil        jwtUtil;
    

    public AuthService(UserRepository userRepository, EmailService emailService, JwtUtil jwtUtil) {
		super();
		this.userRepository = userRepository;
		this.emailService = emailService;
		this.jwtUtil = jwtUtil;
	}

	// ── STEP 1: Email daalo → OTP bhejo ──────────────
    public ApiResponse<?> sendOtp(SendOtpRequest req) {

        String email     = req.getEmail().toLowerCase().trim();
        boolean isNewUser = !userRepository.existsByEmail(email);

        User user;

        if (isNewUser) {
            // Naya user — auto create karo
            user = new User();
            user.setEmail(email);
            user.setRole(User.Role.CUSTOMER);
            user.setActive(true);
        } else {
            // Existing user
            user = userRepository.findByEmail(email).get();
        }

        // OTP generate karo
        String otp = generateOtp();
        user.setOtp(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(10));
        userRepository.save(user);

        // Email bhejo
        emailService.sendOtp(email, otp, isNewUser);

        return ApiResponse.success(
            isNewUser
                ? "Naya account! OTP bheja hai: " + email
                : "OTP bheja hai: " + email,
            isNewUser  // frontend ko pata chale new/existing
        );
    }

    // ── STEP 2: OTP verify → JWT token do ────────────
    public ApiResponse<?> verifyOtp(VerifyOtpRequest req) {

        String email = req.getEmail().toLowerCase().trim();

        User user = userRepository.findByEmail(email)
                .orElse(null);

        if (user == null)
            return ApiResponse.error("Email nahi mila!");

        if (user.getOtp() == null)
            return ApiResponse.error("Pehle OTP mangao!");

        if (LocalDateTime.now().isAfter(user.getOtpExpiry()))
            return ApiResponse.error("OTP expire ho gaya! Dobara bhejao.");

        if (!user.getOtp().equals(req.getOtp()))
            return ApiResponse.error("Galat OTP! Dobara try karo.");

        boolean isNewUser = (user.getFullName() == null);

        // OTP clear karo
        user.setOtp(null);
        user.setOtpExpiry(null);
        user.setActive(true);
        userRepository.save(user);

        // JWT Token banao
        String token = jwtUtil.generateToken(
            user.getEmail(),
            user.getRole().name()
        );

        AuthResponse data = new AuthResponse(
            token,
            user.getEmail(),
            user.getFullName(),
            user.getRole().name(),
            isNewUser
        );

        return ApiResponse.success(
            isNewUser
                ? "Login successful! Profile complete karo."
                : "Login successful! Welcome back.",
            data
        );
    }

    // ── STEP 3: Resend OTP ────────────────────────────
    public ApiResponse<?> resendOtp(SendOtpRequest req) {

        String email = req.getEmail().toLowerCase().trim();

        User user = userRepository.findByEmail(email)
                .orElse(null);

        if (user == null)
            return ApiResponse.error("Email nahi mila! Pehle OTP bhejao.");

        // 1 min block — spam prevent karo
        if (user.getOtpExpiry() != null &&
            LocalDateTime.now().isBefore(
                user.getOtpExpiry().minusMinutes(9))) {
            return ApiResponse.error(
                "1 minute baad resend karo!");
        }

        String newOtp = generateOtp();
        user.setOtp(newOtp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(10));
        userRepository.save(user);

        boolean isNewUser = (user.getFullName() == null);
        emailService.sendOtp(email, newOtp, isNewUser);

        return ApiResponse.success("Naya OTP bhej diya!");
    }

    // ── STEP 4: Profile complete (naye user ke liye) ──
    public ApiResponse<?> updateProfile(String email,
                                         String fullName,
                                         String phone) {
        User user = userRepository.findByEmail(email)
                .orElse(null);

        if (user == null)
            return ApiResponse.error("User nahi mila!");

        user.setFullName(fullName);
        user.setPhone(phone);
        userRepository.save(user);

        return ApiResponse.success("Profile update ho gayi!");
    }

    // ── Helper ────────────────────────────────────────
    private String generateOtp() {
        return String.valueOf(100000 +
               new Random().nextInt(900000));
    }
}