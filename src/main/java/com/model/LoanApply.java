package com.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "loanapply")
public class LoanApply {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long loanApplyId;
	
	private String reason;
	
	private double amount;
	
	private String status;
	
	@ManyToMany(mappedBy = "loanApplies", cascade = { CascadeType.PERSIST, CascadeType.MERGE },  fetch = FetchType.EAGER)
	private List<User> users = new ArrayList<User>();
	
	public LoanApply() {
		
	}

	public LoanApply(String reason, double amount, List<User> users) {
		super();
		this.reason = reason;
		this.amount = amount;
		this.users = users;
	}

	public LoanApply(String reason, double amount) {
		super();
		this.reason = reason;
		this.amount = amount;
	}

	public long getLoanApplyId() {
		return loanApplyId;
	}

	public void setLoanApplyId(long loanApplyId) {
		this.loanApplyId = loanApplyId;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public List<User> getUsers() {
		return users;
	}

	public void setUsers(List<User> users) {
		this.users = users;
	}

	@Override
	public String toString() {
		return "LoanApply [loanApplyId=" + loanApplyId + ", reason=" + reason + ", amount=" + amount + ", status="
				+ status + "]";
	}
	
}
