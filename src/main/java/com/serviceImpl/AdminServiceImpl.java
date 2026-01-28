	package com.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import com.dao.AdminRepository;
import com.dao.LoanRepository;
import com.dao.UserRepository;
import com.model.Admin;
import com.model.LoanApply;
import com.model.User;
import com.model.UserAddress;
import com.model.UserPersonalDetails;
import com.service.AdminService;

import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.http.HttpSession;

@Service
public class AdminServiceImpl implements AdminService{

	@Autowired
	public AdminRepository adminRepository;
	
	@Autowired
	public UserRepository userRepository;
	
	@Autowired
	private JavaMailSender mailSender;	
	
	@Autowired
	public LoanRepository loanRepository;
	
	@Override
	public String adminLogin(String adminEmail, String password, HttpSession session, Model model) {
		Admin admin = adminRepository.findByAdminEmailAndPassword(adminEmail, password);
		if(admin != null) {
			session.setAttribute("loggedInAdmin", admin);
			String name = admin.getAdminEmail().split("@")[0];
			String formattedName = name.substring(0,1).toUpperCase() + name.substring(1);
			model.addAttribute("adminName", formattedName);
			return "adminDashboard";
		}else {
			model.addAttribute("error", "Invalid Username or Password");
			return "adminLogin";
		}
	}

	@Override
	public String adminSignUp(String adminEmail, String password, String confirmPassword, Model model) {
		Admin admin = new Admin();
		
		admin.setAdminEmail(adminEmail);
		admin.setPassword(password);
		admin.setConfirmPassword(confirmPassword);
		adminRepository.save(admin);
		
		model.addAttribute("msg", "Admin Registered Succesfully! Please LogIn");
		return "adminLogin";
	}

	@Override
	public String createBankAccount(String fullName, String email, String aadharNumber, String panNumber,
			Long mobileNumber, String district, String mandal, String village, int pincode, Model model) {
		String accountNumber = generateAccountNumber();
		String password = generateRandomPassword();
		
		User user = new User();
		UserAddress userAddress = new UserAddress();
		UserPersonalDetails personalDetails = new UserPersonalDetails();
		
		user.setAccountNumber(accountNumber);
		user.setPassword(password);
		user.setBalance(1000.0);
		personalDetails.setUserName(fullName);
		personalDetails.setUserEmail(email);
		personalDetails.setAadharNumber(aadharNumber);
		personalDetails.setPanNumber(panNumber);
		personalDetails.setMobileNumber(mobileNumber);
		userAddress.setDistrict(district);
		userAddress.setMandal(mandal);
		userAddress.setVillage(village);
		userAddress.setPinCode(pincode);
		
		user.setUserAddress(userAddress);
		userAddress.setUser(user);
		user.setUserPersonalDetails(personalDetails);
		personalDetails.setUser(user);
		
		userRepository.save(user);
		
		try {
	        MimeMessage mimeMessage = mailSender.createMimeMessage();
	        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

	        helper.setFrom("machashravan550@gmail.com");
	        helper.setTo(email);
	        helper.setSubject("Your New Bank Account");
	        helper.setText(
	                "Dear " + fullName + ",\n\n" +
	                "Your bank account has been successfully created!\n\n" +
	                "Account Number: " + accountNumber + "\n" +
	                "Password: " + password + "\n\n" +
	                "Please change your password after first login.\n\n" +
	                "Thanks,\nYour Bank",
	                false  
	        );

	        mailSender.send(mimeMessage); 
	        model.addAttribute("msg", "Account Created Successfully!");

	    } catch (Exception e) {
	        e.printStackTrace();
	        model.addAttribute("msg", "Account created but failed to send email.");
	    }
		model.addAttribute("msg", "Account Created Successfully!");
		return "accountSucess";
	}
	
	public String generateAccountNumber() {
		return "Acc" + (long)(Math.random() * 100000000000L);
	}
	
	public String generateRandomPassword() {
		String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789@#$%";
		StringBuilder sb = new StringBuilder();
		for(int i=0; i<8; i++) {
			int index = (int)(Math.random() * chars.length());
			sb.append(chars.charAt(index));
		}
		return sb.toString();
	}

	@Override
	public List<LoanApply> showAllLoans(Model model) {
		List<LoanApply> loans = loanRepository.findAll();
		model.addAttribute("loans", loans);
		return loans;
	}

	@Override
	public LoanApply updateLoanStatus(long loanApplyId, String status) {
		LoanApply loanApply = loanRepository.findById(loanApplyId).orElse(null);
		
		if(loanApply != null) {
			loanApply.setStatus(status.toUpperCase());
			return loanRepository.save(loanApply);
		}
		return null;
	}

}
