package com.digitalwallet.user_service.dto;

public class LoginRequest {
	private String email;
	private String password;
	public LoginRequest() {
		//default Constructor
	}
	public LoginRequest(String email, String password) {
		this.email=email;
		this.password=password;
	}
	public void setEmail(String email) {
		this.email=email;
		
	}
	public String getEmail() {
		return email;
	}
	public void setPassword(String password) {
		this.password=password;
	}
	public String getPassword() {
		return password;
	}

}
