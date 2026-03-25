package com.mart.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;



public class SendOtpRequest {

    @Email(message = "Valid email daalo")
    @NotBlank(message = "Email required hai")
    private String email;

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
    
    
}