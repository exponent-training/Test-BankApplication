package com.DAO;

import java.util.List;

import com.Entity.Transaction;

public interface TransactionDao {

	void deposit(int accountId, double amount);

	boolean withdraw(int accountId, double amount);

	List<Transaction> getTransactionHistory(int accountId);

}
