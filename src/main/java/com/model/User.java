package com.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long userId;
	
	private String accountNumber;
	
	private String password;
	
	private long otp;
	
	private Boolean passwordReset = false;
	
	private double balance;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "userPersonalDetailsId", referencedColumnName = "userPersonalDetailsId")
	private UserPersonalDetails userPersonalDetails;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "userAddressId", referencedColumnName = "userAddressId")
	private UserAddress userAddress;
	
	@ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinTable(name = "user_loanApplies", 
		joinColumns = {@JoinColumn(name = "userId")},
		inverseJoinColumns = {@JoinColumn(name = "loanApplyId")}
	)
	private List<LoanApply> loanApplies = new ArrayList<LoanApply>();
	
	public User() {
		
	}
	
	public User(String accountNumber, String password, long otp, Boolean passwordReset, double balance,
			UserPersonalDetails userPersonalDetails, UserAddress userAddress) {
		super();
		this.accountNumber = accountNumber;
		this.password = password;
		this.otp = otp;
		this.passwordReset = passwordReset;
		this.balance = balance;
		this.userPersonalDetails = userPersonalDetails;
		this.userAddress = userAddress;
	}

	public User(String accountNumber, String password, long otp, Boolean passwordReset, double balance,
			UserPersonalDetails userPersonalDetails, UserAddress userAddress, List<LoanApply> loanApplies) {
		super();
		this.accountNumber = accountNumber;
		this.password = password;
		this.otp = otp;
		this.passwordReset = passwordReset;
		this.balance = balance;
		this.userPersonalDetails = userPersonalDetails;
		this.userAddress = userAddress;
		this.loanApplies = loanApplies;
	}

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	public UserAddress getUserAddress() {
		return userAddress;
	}

	public void setUserAddress(UserAddress userAddress) {
		this.userAddress = userAddress;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public boolean isPasswordReset() {
        return passwordReset;
    }

    public void setPasswordReset(boolean passwordReset) {
        this.passwordReset = passwordReset;
    }
    
	public long getOtp() {
		return otp;
	}

	public void setOtp(long otp) {
		this.otp = otp;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double d) {
		this.balance = d;
	}

	public UserPersonalDetails getUserPersonalDetails() {
		return userPersonalDetails;
	}

	public void setUserPersonalDetails(UserPersonalDetails userPersonalDetails) {
		this.userPersonalDetails = userPersonalDetails;
	}
	

	public List<LoanApply> getLoanApplies() {
		return loanApplies;
	}

	public void setLoanApplies(List<LoanApply> loanApplies) {
		this.loanApplies = loanApplies;
	}

	@Override
	public String toString() {
		return "User [userId=" + userId + ", accountNumber=" + accountNumber + ", password=" + password + ", otp=" + otp
				+ ", passwordReset=" + passwordReset + ", balance=" + balance + ", userPersonalDetails="
				+ userPersonalDetails + ", userAddress=" + userAddress + "]";
	}
	
	

}
