package com.mart.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service

public class EmailService {

    private final JavaMailSender mailSender;
    

    public EmailService(JavaMailSender mailSender) {
		super();
		this.mailSender = mailSender;
	}


	public void sendOtp(String toEmail, String otp, boolean isNewUser) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(toEmail);
        msg.setSubject("⚡ QuickMart — Your Login OTP");
        msg.setText(
            (isNewUser ? "Welcome to QuickMart!\n\n" : "Welcome back!\n\n") +
            "Tumhara OTP code:\n\n" +
            "🔐  " + otp + "\n\n" +
            "Yeh OTP 10 minute mein expire hoga.\n" +
            "Kisi ke saath share mat karna.\n\n" +
            "— QuickMart Team ⚡"
        );
        mailSender.send(msg);
    }
}