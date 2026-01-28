package com.service;

import java.util.List;

import org.springframework.ui.Model;

import com.model.LoanApply;

import jakarta.servlet.http.HttpSession;

public interface AdminService {

	public String adminLogin(String adminEmail, String password, HttpSession session, Model model);

	public String adminSignUp(String adminEmail, String password, String confirmPassword, Model model);

	public String createBankAccount(String fullName, String email, String aadharNumber, String panNumber,
			Long mobileNumber, String district, String mandal, String village, int pincode, Model model);

	public LoanApply updateLoanStatus(long loanApplyId, String status);

	public List<LoanApply> showAllLoans(Model model);
 
}
