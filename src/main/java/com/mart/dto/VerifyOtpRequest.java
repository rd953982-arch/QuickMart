package com.mart.dto;

import jakarta.validation.constraints.*;

public class VerifyOtpRequest {

    @Email(message = "Valid email daalo")
    @NotBlank(message = "Email required hai")
    private String email;

    @NotBlank(message = "OTP required hai")
    @Size(min = 6, max = 6, message = "OTP 6 digits ka hona chahiye")
    private String otp;

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

}