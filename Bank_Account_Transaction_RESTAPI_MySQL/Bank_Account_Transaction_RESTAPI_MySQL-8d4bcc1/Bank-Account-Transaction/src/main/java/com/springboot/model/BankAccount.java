package com.springboot.model;

import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.Table;

@Entity
@Table(name="bank_account")
public class BankAccount {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String name;
	private double balance;
	private String status;
	
	private LocalDateTime create_at;
	private LocalDateTime update_at;
	private LocalDateTime last_transaction_at;
	
	private String last_transaction_Type;
	private Double last_transaction_Amount;
	
	private boolean account_Acctive=true;
	
	@PrePersist
	protected void onCreate() {
		create_at=LocalDateTime.now();
		update_at=LocalDateTime.now();
	}
	
	@PreUpdate
	protected void onUpdate() {
		update_at=LocalDateTime.now();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDateTime getCreate_at() {
		return create_at;
	}

	public void setCreate_at(LocalDateTime create_at) {
		this.create_at = create_at;
	}

	public LocalDateTime getUpdate_at() {
		return update_at;
	}

	public void setUpdate_at(LocalDateTime update_at) {
		this.update_at = update_at;
	}

	public LocalDateTime getLast_transaction_at() {
		return last_transaction_at;
	}

	public void setLast_transaction_at(LocalDateTime last_transaction_at) {
		this.last_transaction_at = last_transaction_at;
	}

	public String getLast_transaction_Type() {
		return last_transaction_Type;
	}

	public void setLast_transaction_Type(String last_transaction_Type) {
		this.last_transaction_Type = last_transaction_Type;
	}

	public Double getLast_transaction_Amount() {
		return last_transaction_Amount;
	}

	public void setLast_transaction_Amount(Double last_transaction_Amount) {
		this.last_transaction_Amount = last_transaction_Amount;
	}

	public boolean isAccount_Acctive() {
		return account_Acctive;
	}

	public void setAccount_Acctive(boolean account_Acctive) {
		this.account_Acctive = account_Acctive;
	}

}
