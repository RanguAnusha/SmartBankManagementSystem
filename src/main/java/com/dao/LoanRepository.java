package com.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.model.LoanApply;

public interface LoanRepository extends JpaRepository<LoanApply, Long> {

	@Query("SELECT l FROM LoanApply l JOIN l.users u WHERE u.userId = :userId")
	List<LoanApply> findLoansByUserId(@Param("userId") long userId);
}
