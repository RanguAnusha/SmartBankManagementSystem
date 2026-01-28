package com.service;

import java.util.List;

import org.springframework.ui.Model;

import com.model.Transaction;

import jakarta.servlet.http.HttpSession;

public interface UserService {

	String userLogin(String accountNumber, String password, HttpSession session, Model model);

	String resetPassword(String password, HttpSession session, Model model);

	String otpVerification(long otp, HttpSession httpSession, Model model);

	double getAccountBalance(String accountNumber, HttpSession httpSession);

	String transferFunds(String receiverAccountNumber, double amount, HttpSession httpSession, Model model);

	String getLoanApplyPage(String reason, double amount, Model model, HttpSession httpSession);

	String getLoanStatus(HttpSession httpSession, Model model);

	List<Transaction> getUserTransactions(String accountNumber, int page, int size);

	long getTotalPages(String accountNumber, int size);

	String resendOTP(HttpSession httpSession, Model model);

}
