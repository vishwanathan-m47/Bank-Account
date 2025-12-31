package com.springboot.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.springboot.model.BankAccount;
import com.springboot.repository.BankAccountRepository;

@Service
public class BankAccountService {
	private  final BankAccountRepository repository;
	
	public BankAccountService(BankAccountRepository repository) {
		this.repository=repository;
	}
	
	//Create Account
	public BankAccount createAccount(BankAccount account) {
		if(account.getBalance()<1000) {
			throw new RuntimeException("Initial balance must be ata least Rs.1000");
		}
		if(account.getBalance()<0) {
			throw new RuntimeException("Balance cannot be negative");
		}
		return repository.save(account);
	}
	
	//Deposit
	public BankAccount deposit(Long id,double amount) {
		BankAccount acc=repository.findById(id).orElseThrow(()->new RuntimeException("Acount not found"));
		
		acc.setBalance(acc.getBalance()+amount);
		acc.setLast_transaction_Type("Deposit");
		acc.setLast_transaction_Amount(amount);
		acc.setLast_transaction_at(LocalDateTime.now());
		
		return repository.save(acc);
	}
	
	//Withdraw
	public BankAccount withdraw(Long id,double amount) {
		if(amount<=0) {
			throw new RuntimeException("Withdraw amount must be greater than zero");
		}
		BankAccount acc=repository.findById(id).orElseThrow(()->new RuntimeException("Account not found"));
		if(acc.getBalance()-amount<0) {
			throw new RuntimeException("Balance cannot be negative");
		}
		
		acc.setBalance(acc.getBalance()-amount);
		acc.setLast_transaction_Type("Withdraw");
		acc.setLast_transaction_Amount(amount);
		acc.setLast_transaction_at(LocalDateTime.now());
		
		return repository.save(acc);
	}
	
	//Balance inquiry
	public double getBalance(Long id) {
		return repository.findById(id).orElseThrow(()->new RuntimeException("Account not found")).getBalance();
	}

}
