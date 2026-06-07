package model;

import java.time.LocalDate;

public class UserInfo {
	private int id;
	private LocalDate date;
	private String username;
	private String email;
	private String inquiry;
	
	public UserInfo(int id,LocalDate date, String username, String email, String inquiry) {
		this.id = id;
		this.date = date;
		this.username = username;
		this.email = email;
		this.inquiry = inquiry;
	}
	
	public UserInfo() {}
	
	public int getId() {
		return id;
	}
	
	public LocalDate getDate() {
		return date;
	}
	
	public String getUsername() {
		return username;
	}
	
	public String getEmail() {
		return email;
	}
	
	public String getInquiry() {
		return inquiry;
	}
}
