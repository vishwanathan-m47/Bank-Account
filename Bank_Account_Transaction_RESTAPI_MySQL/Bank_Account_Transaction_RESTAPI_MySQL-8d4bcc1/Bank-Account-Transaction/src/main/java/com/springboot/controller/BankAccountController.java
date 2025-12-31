package com.springboot.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.model.BankAccount;
import com.springboot.service.BankAccountService;

@RestController
@RequestMapping("/accounts")
public class BankAccountController {
	 private final BankAccountService service;

	    public BankAccountController(BankAccountService service) {
	        this.service = service;
	    }

	    // Create Account
	    @PostMapping
	    public BankAccount create(@RequestBody BankAccount account) {
	        return service.createAccount(account);
	    }

	    // Deposit
	    @PostMapping("/{id}/deposit")
	    public Map<String, Object> deposit(
	            @PathVariable Long id,
	            @RequestParam double amount) {

	        BankAccount acc = service.deposit(id, amount);

	        Map<String, Object> response = new HashMap<>();
	        response.put("message", "Deposit successful");
	        response.put("accountId", acc.getId());
	        response.put("balance", acc.getBalance());
	        response.put("lastTransactionType", acc.getLast_transaction_Type());
	        response.put("lastTransactionAmount", acc.getLast_transaction_Amount());
	        return response;
	    }

	    // Withdraw
	    @PostMapping("/{id}/withdraw")
	    public Map<String, Object> withdraw(
	            @PathVariable Long id,
	            @RequestParam double amount) {

	        BankAccount acc = service.withdraw(id, amount);

	        Map<String, Object> response = new HashMap<>();
	        response.put("message", "Withdrawal successful");
	        response.put("accountId", acc.getId());
	        response.put("balance", acc.getBalance());
	        response.put("lastTransactionType", acc.getLast_transaction_Type());
	        response.put("lastTransactionAmount", acc.getLast_transaction_Amount());
	        return response;
	    }

	    // Balance Inquiry
	    @GetMapping("/{id}/balance")
	    public Map<String, Object> balance(@PathVariable Long id) {
	        Map<String, Object> response = new HashMap<>();
	        response.put("balance", service.getBalance(id));
	        return response;
	    }

}
