package com.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.model.BankAccount;

public interface BankAccountRepository extends JpaRepository<BankAccount,Long> {

}
