package com.Service;

import java.util.List;

import com.DAO.AccountDao;
import com.DAO.AccountDaoImpl;

public class AccountServiceImpl implements AccountService {

	private static AccountDao accountDAO = new AccountDaoImpl();

	public void viewBalance(int accountId) {

		double balance = accountDAO.getBalance(accountId);
		if (balance >= 0) {
			System.out.println(" Balance: " + balance);
		} else {
			System.out.println(" Account not found.");
		}

	}

	@Override
	public void openAccount(int userId, String accountNumber, double balance, String type) {

		accountDAO.openNewAccount(userId, accountNumber, balance, type);

	}

	@Override
	public void viewDetails(int accountId) {

		accountDAO.getAccountDetails(accountId);

	}

	@Override
	public void closeAccount(int accountId) {

		accountDAO.closeAccount(accountId);
	}

	@Override
	public void viewMiniStatement(int accountNumber) {

		System.out.println("\n--- Mini Statement (Last 5 Transactions) ---");
		List<String> miniStatement = accountDAO.getMiniStatement(accountNumber);

		if (miniStatement.isEmpty()) {
			System.out.println("No recent transactions found.");
		} else {
			for (String tx : miniStatement) {
				System.out.println(tx);
			}
		}

	}
}
