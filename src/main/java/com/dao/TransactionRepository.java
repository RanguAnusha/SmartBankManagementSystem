package com.dao;

import org.springframework.data.domain.Pageable;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.model.Transaction;

@Repository
@Transactional
public interface TransactionRepository extends JpaRepository<Transaction, Integer> {

	@Query("FROM Transaction t WHERE t.fromAccount = :acc OR t.toAccount = :acc ORDER BY t.transactionDate DESC")
    List<Transaction> getTransactionByAccount(@Param("acc") String accountNumber);

    @Query("FROM Transaction t WHERE t.fromAccount = :acc OR t.toAccount = :acc ORDER BY t.transactionDate DESC")
    List<Transaction> getUserTransactions(@Param("acc") String accountNumber, Pageable pageable);

    @Query("SELECT COUNT(t.transactionId) FROM Transaction t WHERE t.fromAccount = :acc OR t.toAccount = :acc")
    long countTransactions(@Param("acc") String accountNumber);
    
    Page<Transaction> findByFromAccountOrToAccountOrderByTransactionDateDesc(
            String fromAccount, String toAccount, Pageable pageable
    );

    long countByFromAccountOrToAccount(String fromAccount, String toAccount);
    
    @Query("SELECT t FROM Transaction t WHERE t.fromAccount = :acc OR t.toAccount = :acc ORDER BY t.transactionDate DESC")
    List<Transaction> findByAccountNumber(@Param("acc") String accountNumber, Pageable pageable);

    @Query("SELECT COUNT(t) FROM Transaction t WHERE t.fromAccount = :acc OR t.toAccount = :acc")
    long countByAccountNumber(@Param("acc") String accountNumber);
	}

