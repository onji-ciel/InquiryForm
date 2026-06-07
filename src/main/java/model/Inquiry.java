package model;

public class Inquiry {
	private String name;
	private String mail;
	private String inquiry;
	private int id;
	
	public Inquiry(String name, String mail, String inquiry, int id) {
		this.name = name;
		this.mail = mail;
		this.inquiry = inquiry;
		this.id = id;
	}
	
	public String getName() {
		return name;
	}
	
	public String getMail() {
		return mail;
	}
	
	public String getInquiry() {
		return inquiry;
	}
	
	public int getId() {
		return id;
	}
}
