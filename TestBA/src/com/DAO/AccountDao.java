package com.DAO;

import java.util.List;

public interface AccountDao {

	double getBalance(int accountId);

	void openNewAccount(int userId, String accountNumber, double balance, String type);

	void getAccountDetails(int accountId);

	void closeAccount(int accountId);

	List<String> getMiniStatement(int accountNumber);

}
