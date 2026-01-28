package com.dao;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    User findByAccountNumberAndPassword(String accountNumber, String password);

    @Query("SELECT u FROM User u WHERE u.userId = :userId AND u.otp = :otp")
    User findByOtpAndUserId(@Param("otp") long otp,@Param("userId") long userId);

    User findByAccountNumber(String accountNumber);

    @Modifying
    @Query("UPDATE User u SET u.password = :password, u.passwordReset = true WHERE u.userId = :userId")
    int updatePassword(@Param("password") String password,@Param("userId") long userId);

}
