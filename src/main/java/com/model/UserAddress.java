package com.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "useraddress")
public class UserAddress {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long userAddressId;

	private String district;
	
	private String mandal;
	
	private String village;
	
	private int pinCode;
	
	@OneToOne(mappedBy = "userAddress")
	private User user;
	
	public UserAddress() {
		
	}

	public UserAddress(String district, String mandal, String village, int pinCode, User user) {
		super();
		this.district = district;
		this.mandal = mandal;
		this.village = village;
		this.pinCode = pinCode;
		this.user = user;
	}

	public Long getUserAddressId() {
		return userAddressId;
	}

	public void setUserAddressId(Long userAddressId) {
		this.userAddressId = userAddressId;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getMandal() {
		return mandal;
	}

	public void setMandal(String mandal) {
		this.mandal = mandal;
	}

	public String getVillage() {
		return village;
	}

	public void setVillage(String village) {
		this.village = village;
	}

	public int getPinCode() {
		return pinCode;
	}

	public void setPinCode(int pinCode) {
		this.pinCode = pinCode;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "UserAddress [userAddressId=" + userAddressId + ", district=" + district + ", mandal=" + mandal
				+ ", village=" + village + ", pinCode=" + pinCode + "]";
	}
	
	
}
