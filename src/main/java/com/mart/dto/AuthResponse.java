package com.mart.dto;

import lombok.AllArgsConstructor;
import lombok.Data;


public class AuthResponse {

    private String  token;
    private String  email;
    private String  fullName;
    private String  role;
    private boolean isNewUser;
	public AuthResponse(String token, String email, String fullName, String role, boolean isNewUser) {
		super();
		this.token = token;
		this.email = email;
		this.fullName = fullName;
		this.role = role;
		this.isNewUser = isNewUser;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public boolean isNewUser() {
		return isNewUser;
	}
	public void setNewUser(boolean isNewUser) {
		this.isNewUser = isNewUser;
	}  
    
}