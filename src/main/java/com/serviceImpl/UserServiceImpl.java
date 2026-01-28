package com.serviceImpl;

import org.springframework.data.domain.Pageable;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;

import com.dao.LoanRepository;
import com.dao.TransactionRepository;
import com.dao.UserRepository;
import com.model.LoanApply;
import com.model.Transaction;
import com.model.User;
import com.service.UserService;

import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.http.HttpSession;

@Service
@Transactional
public class UserServiceImpl implements UserService {

	@Autowired
	public UserRepository userRepository;

	@Autowired
	private JavaMailSender mailSender;
	
	@Autowired
	public TransactionRepository transactionRepository;
	
	@Autowired
	public LoanRepository loanRepository;

	@Override
	public String userLogin(String accountNumber, String password, HttpSession session, Model model) {
		User user = userRepository.findByAccountNumberAndPassword(accountNumber, password);

		if (user == null) {
			model.addAttribute("error", "Invalid Account Number or Password");
			return "userLogin";
		}

		session.setAttribute("otpUserId", user.getUserId());

		if (!user.isPasswordReset()) {
			session.setAttribute("userId", user.getUserId());
			return "resetPasswordForm";
		}
		
		long otp = generateOTP();
		user.setOtp(otp);
		userRepository.save(user);

		try {
			MimeMessage mimeMessage = mailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);
			session.setAttribute("loggedInUser", user);

			helper.setFrom("machashravan550@gmail.com");
			helper.setTo(user.getUserPersonalDetails().getUserEmail());
			helper.setSubject("OTP Verification");
			helper.setText("Dear " + user.getUserPersonalDetails().getUserName() + ",\n\n"
					+ "Your OTP for Account login is: " + otp + ",\n\n" + "Thanks,\nYour Bank", false 
			);

			mailSender.send(mimeMessage); 
			model.addAttribute("msg", "Otp Sent Successfully!");

		} catch (Exception e) {
			e.printStackTrace();
			model.addAttribute("msg", "Invalid Email for sending OTP");
		}
		return "otpVerification";
	}

	@Override
	public String resetPassword(String password, HttpSession session, Model model) {
		Long userId = (Long) session.getAttribute("userId");
		userRepository.updatePassword(password, userId);

		session.invalidate();
		model.addAttribute("msg", "Password updated successfully. Please login again.");

		return "userLogin";
	}

	@Override
	public String otpVerification(long otp, HttpSession httpSession, Model model) {
		Long userId = (Long) httpSession.getAttribute("otpUserId");

		if (userId == null) {
			model.addAttribute("error", "Session expired. Please login again.");
			return "userLogin";
		}

		User user = userRepository.findByOtpAndUserId(otp, userId);

		if (user != null) {
			httpSession.setAttribute("loggedInuser", user);
			model.addAttribute("userName", user.getUserPersonalDetails().getUserName());
			return "userDashboard";
		} else {
			model.addAttribute("error", "Invalid Username or Password");
			return "otpVerification";
		}
	}
	
	@Override
	public String resendOTP(HttpSession httpSession, Model model) {
		User user = (User) httpSession.getAttribute("loggedInUser");
		
		
		long otp = generateOTP();
		user.setOtp(otp);
		userRepository.save(user);
		
		try {
			MimeMessage mimeMessage = mailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);
			httpSession.setAttribute("loggedInUser", user);

			helper.setFrom("machashravan550@gmail.com");
			helper.setTo(user.getUserPersonalDetails().getUserEmail());
			helper.setSubject("OTP Verification");
			helper.setText("Dear " + user.getUserPersonalDetails().getUserName() + ",\n\n"
					+ "Your OTP for Account login is: " + otp + ",\n\n" + "Thanks,\nYour Bank", false 
			);

			mailSender.send(mimeMessage); 
			model.addAttribute("msg", "Otp Sent Successfully!");

		} catch (Exception e) {
			e.printStackTrace();
			model.addAttribute("msg", "Invalid Email for sending OTP");
		}
		return "otpVerification";
	}
	
	@Override
	public double getAccountBalance(String accountNumber, HttpSession httpSession) {
		User user = (User) httpSession.getAttribute("loggedInuser");
		if(user != null) {
			return user.getBalance();
		}
		return 0.0;
	}

	@Override
	public String transferFunds(String receiverAccountNumber, double amount, HttpSession httpSession, Model model) {
		User sender = (User) httpSession.getAttribute("loggedInuser");
		
		if(sender == null) {
            model.addAttribute("msg", "Session expired. Please log in again.");
            return "userLogin";
        }
		
		if(sender.getAccountNumber().equals(receiverAccountNumber)) {
			 model.addAttribute("msg", "You cannot transfer to your own account.");
	         return "transferFunds";
		}
		
		User receiver = userRepository.findByAccountNumber(receiverAccountNumber);
		if(receiver == null) {
            model.addAttribute("msg", "Receiver account not found!");
            return "transferFunds";
        }
		
		if(sender.getBalance() < amount) {
			model.addAttribute("msg", "Insufficient balance!");
            return "transferFunds";
		}
		
		sender.setBalance(sender.getBalance() - amount);
		receiver.setBalance(receiver.getBalance() + amount);
		
		userRepository.save(sender);
		userRepository.save(receiver);
		
		Date now = new Date();
		Transaction debitTx = new Transaction(sender.getAccountNumber(), receiver.getAccountNumber(), amount, "DEBIT", "SUCCESS", now);
		
		transactionRepository.save(debitTx);
		
		httpSession.setAttribute("logedInuser", sender);
		model.addAttribute("msg", "Transfer successful! ₹" + amount + " sent to " + receiver.getUserPersonalDetails().getUserName());
        return "fundSucess";
	}
	
	@Override
	public List<Transaction> getUserTransactions(String accountNumber, int page, int size) {
	    Pageable pageable = (Pageable) PageRequest.of(page, size);
	    return transactionRepository
	            .findByFromAccountOrToAccountOrderByTransactionDateDesc(accountNumber, accountNumber, pageable)
	            .getContent();
	}
	
	 @Override
	    public long getTotalPages(String accountNumber, int size) {
	        long total = transactionRepository.countByAccountNumber(accountNumber);
	        return (total + size - 1) / size; 
	    }

	@Transactional
	@Override
	public String getLoanApplyPage(String reason, double amount, Model model, HttpSession httpSession) {
		LoanApply loanApply = new LoanApply(reason, amount);
		loanApply.setStatus("Pending");
		User user = (User) httpSession.getAttribute("loggedInuser");
		
		if(user != null) {
			user.getLoanApplies().add(loanApply);
			loanApply.getUsers().add(user);
			
			userRepository.save(user);
			
			httpSession.setAttribute("loans", loanApply);
		}
		
		return "loanApplySucess";
	}
	
	@Override
	public String getLoanStatus(HttpSession httpSession, Model model) {
		User user = (User) httpSession.getAttribute("loggedInuser");
		
		if (user == null) {
			model.addAttribute("msg", "Session expired. Please log in again.");
			return "userLogin";
		}
		
		List<LoanApply> loans = loanRepository.findLoansByUserId(user.getUserId());
		
		model.addAttribute("accountNumber", user.getAccountNumber());
		model.addAttribute("loans", loans);
		
		return "loanStatus";
	}
	
	public int generateOTP() {
		return (int) (Math.random() * 1000000L);
	}

	

}
