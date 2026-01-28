package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.service.AdminService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminController {
	
	@Autowired
	private AdminService adminService;

	@GetMapping("/login")
	public String showAdminLoginPage() {
		return "adminLogin";
	}
	
	@PostMapping("/login")
	public String adminLogin(@RequestParam(name = "adminEmail") String adminEmail, 
							 @RequestParam(name = "password") String password,
							 HttpSession session,
							 Model model
							 ) {
		return adminService.adminLogin(adminEmail, password, session, model);
	}
	
	@GetMapping("/signUp")
	public String showAdminSignUpPage() {
		return "adminSignUp";
	}
	
	@PostMapping("/signUp")
	public String adminSignUp(@RequestParam(name = "adminEmail") String adminEmail, 
			 				  @RequestParam(name = "password") String password,
			 				  @RequestParam(name = "confirmPassword") String confirmPassword,
			 				  Model model) {
		return adminService.adminSignUp(adminEmail, password, confirmPassword, model);
	}
	
	@GetMapping("/createAccount")
	public String showCreateBankAccoutPage() {
		return "createBankAccount";
	}
	
	@PostMapping("/createAccount")
	public String createBankAccount(@RequestParam(name = "fullName") String fullName, 
									@RequestParam(name = "email") String email,
									@RequestParam(name = "aadharNumber") String aadharNumber,
									@RequestParam(name = "panNumber") String panNumber, 
									@RequestParam(name = "mobileNumber") Long mobileNumber,
									@RequestParam(name = "district") String district,
									@RequestParam(name = "mandal") String mandal, 
									@RequestParam(name = "village") String village,
									@RequestParam(name = "pincode") int pincode,
									Model model){
		return adminService.createBankAccount(fullName, email, aadharNumber, panNumber, mobileNumber, district, mandal, village, pincode, model);
	}
	
	@GetMapping("/logOut")
	public String logOut() {
		return "adminLogin";
	}
	
	@GetMapping("/adminDashboard")
	public String retrunToAdminDashboardFromAccountCreation() {
		return "adminDashboard";
	}
	
	@GetMapping("/allLoans")
	public String showAllLoans(Model model) {
		adminService.showAllLoans(model);
		return "allLoans";
	}
	
	@PostMapping("/updateStatus")
	public String updateLoansStatus(@RequestParam(name = "loanApplyId") long loanApplyId, @RequestParam(name = "status") String status) {
		adminService.updateLoanStatus(loanApplyId, status);
		return "redirect:/bank/admin/allLoans";
	}
}
