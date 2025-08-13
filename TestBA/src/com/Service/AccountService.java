package com.Service;

public interface AccountService {

	public void viewBalance(int accountId);

	public void viewDetails(int accountId);

	public void openAccount(int userId, String accountNumber, double balance, String type);

	public void closeAccount(int accountId);

	public void viewMiniStatement(int accountNumber);
}
