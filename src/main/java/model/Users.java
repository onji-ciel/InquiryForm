package model;

public class Users {
	private int id;
	private String username;
	private String email;
	private String password;
	
	public Users(int id,String username,String email,String password) {
		this.id = id;
		this.username = username;
		this.email = email;
		this.password = password;
	}
	
	public Users() {
	}
	
	public int getId() {
		return id;
	}
	
	public String getUsername() {
		return username;
	}
	
	public String getEmail() {
		return email;
	}
	
	public String getPassword() {
		return password;
	}
}

