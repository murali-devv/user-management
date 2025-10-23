package com.murali.model;

public class userModel {
	private int userId;
	private String firstname;
	private String lastname;
	private String username;
	private String email;
	private String password;
	private Long phonenumber;
	
	public userModel() {
		
	}
	

	public userModel(int userId,String firstname, String lastname, String username, String email, String password,
			Long phonenumber) {
		super();
		this.userId = userId;
		this.firstname = firstname;
		this.lastname = lastname;
		this.username = username;
		this.email = email;
		this.password = password;
		this.phonenumber = phonenumber;
	}

	
	

	public int getUserId() {
		return userId;
	}


	public void setUserId(int userId) {
		this.userId = userId;
	}


	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}


	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	

	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}

	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}

	
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

	
	public Long getPhonenumber() {
		return phonenumber;
	}
	public void setPhonenumber(Long phonenumber) {
		this.phonenumber = phonenumber;
	}

	public String toString() {
		return userId+""+
			   firstname+" "+
	           lastname+" "+
			   username+" "+
	           email+" "+
			   password+" "+
	           phonenumber;
		
	}
	
	
}
