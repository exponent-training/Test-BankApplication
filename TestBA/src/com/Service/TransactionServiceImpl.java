package com.Service;

import java.util.List;

import com.DAO.TransactionDao;
import com.DAO.TransactionDaoImpl;
import com.Entity.Transaction;

public class TransactionServiceImpl implements TransactionService {

	private static TransactionDao transactionDAO = new TransactionDaoImpl();

	@Override
	public void depositMoney(int accountId, double amount) {

		transactionDAO.deposit(accountId, amount);

	}

	@Override
	public boolean withdrawMoney(int accountId, double amount) {
		return transactionDAO.withdraw(accountId, amount);
	}
	
	@Override
	public List<Transaction> viewTransactionHistory(int accountId) {
		 return transactionDAO.getTransactionHistory(accountId);
	}
}
