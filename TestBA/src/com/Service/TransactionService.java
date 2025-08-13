package com.Service;

import java.util.List;

import com.Entity.Transaction;

public interface TransactionService {

	 public void depositMoney(int accountId, double amount);
	 
	 public boolean withdrawMoney(int accountId, double amount);
	 
	 public List<Transaction> viewTransactionHistory(int accountId) ;
}
