package com.tap.model;

import java.sql.Timestamp;

public class User {
	private int UserId;
	private String UserName;
	private String password;
	private String Email;
	private String Address;
	private String Role;
	private Timestamp CreatedDate;
	private Timestamp LastLoginDate;

	public User() {

	}
	

	public User(int userId, String userName, String password, String email, String address, String role,
			Timestamp createdDate, Timestamp lastLoginDate) {
		super();
		UserId = userId;
		UserName = userName;
		this.password = password;
		this.Email = email;
		this.Address = address;
		this.Role = role;
		CreatedDate = createdDate;
		LastLoginDate = lastLoginDate;
		
		
	}


	public int getUserId() {
		return UserId;
	}


	public void setUserId(int userId) {
		UserId = userId;
	}


	public User(String userName, String password, String email, String address, String role) {

		super();
		UserName = userName;
		this.password = password;
		this.Email = email;
		this.Address = address;
		this.Role = role;
		
	}

	public String getUserName() {
		return UserName;
	}

	public void setUserName(String userName) {
		UserName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		this.Email = email;
	}

	public String getAddress() {
		return Address;
	}

	public void setAddress(String Address) {
		this.Address = Address;
	}

	public String getRole() {
		return Role;
	}

	public void setRole(String Role) {
		this.Role = Role;
	}

	public Timestamp getCreatedDate() {
		return CreatedDate;
	}

	public void setCreatedDate(Timestamp createdDate) {
		CreatedDate = createdDate;
	}

	public Timestamp getLastLoginDate() {
		return LastLoginDate;
	}

	public void setLastLoginDate(Timestamp lastLoginDate) {
		LastLoginDate = lastLoginDate;
	}

	@Override
	public String toString() {
		return "User [UserId=" + UserId + ", UserName=" + UserName + ", password=" + password
				+ ", email=" + Email + ", address=" + Address + ", role=" + Role
				+ ", CreatedDate=" + CreatedDate + ", LastLoginDate=" + LastLoginDate + "]";
	}
}