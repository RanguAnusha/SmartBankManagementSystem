package com.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "userpersonaldetails")
public class UserPersonalDetails {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int userPersonalDetailsId;

	@Column(nullable = false)
	private String userName;
	
	@Column(nullable = false)
	private String userEmail;
	
	@Column(nullable = false)
	private String aadharNumber;
	
	@Column(nullable = false)
	private String panNumber;
	
	@Column(nullable = false)
	private Long mobileNumber;
	
	@OneToOne(mappedBy = "userPersonalDetails")
	private User user;
	
	public UserPersonalDetails() {
		
	}

	public UserPersonalDetails(String userName, String userEmail, String aadharNumber, String panNumber,
			long mobileNumber, User user) {
		super();
		this.userName = userName;
		this.userEmail = userEmail;
		this.aadharNumber = aadharNumber;
		this.panNumber = panNumber;
		this.mobileNumber = mobileNumber;
		this.user = user;
	}

	public int getUserPersonalDetailsId() {
		return userPersonalDetailsId;
	}

	public void setUserPersonalDetailsId(int userPersonalDetailsId) {
		this.userPersonalDetailsId = userPersonalDetailsId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	public String getAadharNumber() {
		return aadharNumber;
	}

	public void setAadharNumber(String aadharNumber) {
		this.aadharNumber = aadharNumber;
	}

	public String getPanNumber() {
		return panNumber;
	}

	public void setPanNumber(String panNumber) {
		this.panNumber = panNumber;
	}

	public Long getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(Long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "UserPersonalDetails [userPersonalDetailsId=" + userPersonalDetailsId + ", userName=" + userName
				+ ", userEmail=" + userEmail + ", aadharNumber=" + aadharNumber + ", panNumber=" + panNumber
				+ ", mobileNumber=" + mobileNumber + "]";
	}
	
}
