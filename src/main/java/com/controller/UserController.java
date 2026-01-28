package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.dao.TransactionRepository;
import com.model.Transaction;
import com.model.User;
import com.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/user")
public class UserController {

	@Autowired
	public UserService userService;

	@Autowired
	public TransactionRepository transactionRepository;

	@GetMapping("/login")
	public String showResetPasswordPage() {
		return "userLogin";
	}

	@PostMapping("/login")
	public String userLogin(@RequestParam(name = "accountNumber") String accountNumber,
			@RequestParam(name = "password") String password, HttpSession session, Model model) {
		return userService.userLogin(accountNumber, password, session, model);
	}

	@PostMapping("/resetPassword")
	public String resetPassword(@RequestParam(name = "password") String password, HttpSession session, Model model) {
		return userService.resetPassword(password, session, model);
	}

	@PostMapping("/otpVerify")
	public String otpVerification(@RequestParam(name = "otp") long otp, HttpSession httpSession, Model model) {
		return userService.otpVerification(otp, httpSession, model);
	}
	
	@GetMapping("/resendOTP")
	public String resendOTP(HttpSession httpSession, Model model) {
		return userService.resendOTP(httpSession, model);
	}

	@GetMapping("/viewBalance")
	public String viewBalance(@RequestParam(name = "accountNumber", required = false) String accountNumber, Model model,
			HttpSession httpSession) {
		double balance = userService.getAccountBalance(accountNumber, httpSession);
		model.addAttribute("accountNumber", accountNumber);
		model.addAttribute("balance", balance);
		return "viewBalance";
	}

	@GetMapping("/userdashboard")
	public String showUserDashboard() {
		return "userDashboard";
	}

	@GetMapping("/logout")
	public String goToUserLoginPage() {
		return "userLogin";
	}

	@GetMapping("/transferfunds")
	public String transferFunds() {
		return "transferFunds";
	}

	@PostMapping("/transferfunds")
	public String transferFunds(@RequestParam(name = "receiverAccountNumber") String receiverAccountNumber,
			@RequestParam(name = "amount") double amount, HttpSession httpSession, Model model) {
		return userService.transferFunds(receiverAccountNumber, amount, httpSession, model);
	}
	
	@GetMapping("/transferFunds")
	public String backToFundTransfer() {
		return "transferFunds";
	}

	@GetMapping("/trasactions")
	public String getTransactions(HttpSession httpSession, Model model) {
		User user = (User) httpSession.getAttribute("loggedInuser");

		if (user == null) {
			model.addAttribute("msg", "Session expired. Please log in again.");
			return "userLogin";
		}

		List<Transaction> transactions = transactionRepository.getTransactionByAccount(user.getAccountNumber());
		model.addAttribute("transactions", transactions);
		model.addAttribute("accountNumber", user.getAccountNumber());

		return "transactions";
	}

	@GetMapping("/ministatement")
	public String showMiniStatement(
	        @RequestParam(name = "page", defaultValue = "0") int page,
	        Model model,
	        HttpSession httpSession) {

	    User user = (User) httpSession.getAttribute("loggedInuser");
	    int size = 10;

	    if (user == null) {
	        model.addAttribute("msg", "Session expired. Please log in again.");
	        return "userLogin";
	    }

	    List<Transaction> transactions = userService.getUserTransactions(user.getAccountNumber(), page, size);
	    long totalPages = userService.getTotalPages(user.getAccountNumber(), size);

	    model.addAttribute("transactions", transactions);
	    model.addAttribute("currentPage", page);
	    model.addAttribute("totalPages", totalPages);
	    model.addAttribute("accountNumber", user.getAccountNumber());

	    return "miniStatement";
	}

	
	@GetMapping("/loanapply")
	public String getLoanApplyPage() {
		return "loanApply";
	}
	
	@PostMapping("/loanapply")
	public String getLoanApplyPage(@RequestParam(name = "reason") String reason, @RequestParam(name = "amount") double amount, Model model, HttpSession httpSession) {
		return userService.getLoanApplyPage(reason, amount, model, httpSession);
	}
	
	@GetMapping("/loanstatus")
	public String getLoanStatus(HttpSession httpSession, Model model) {
		return userService.getLoanStatus(httpSession, model);
	}
	
}
