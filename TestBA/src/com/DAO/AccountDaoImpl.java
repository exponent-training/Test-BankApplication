package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class AccountDaoImpl implements AccountDao {

	@Override
	public double getBalance(int accountId) {

		try {
			Connection conn = Myconnection.getConnection();

			String sql = "SELECT balance FROM accounts WHERE account_id = ?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, accountId);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				return rs.getDouble("balance");
			}
		} catch (Exception e) {
			System.out.println(e);
		}

		return -1;
	}

	@Override
	public void openNewAccount(int userId, String accountNumber, double initialBalance, String accountType) {
		try {
			Connection conn = Myconnection.getConnection();

			String sql = "INSERT INTO accounts (user_id, account_number, balance, account_type) VALUES (?, ?, ?, ?)";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, userId);
			ps.setString(2, accountNumber);
			ps.setDouble(3, initialBalance);
			ps.setString(4, accountType);
			ps.executeUpdate();
			System.out.println("New account opened successfully!");
		} catch (Exception e) {
			System.out.println(e);
		}

	}

	@Override
	public void getAccountDetails(int accountId) {
		try {
			Connection conn = Myconnection.getConnection();

			String sql = "SELECT * FROM accounts WHERE account_id = ?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, accountId);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				System.out.println("Account Number: " + rs.getString("account_number"));
				System.out.println("Balance: " + rs.getDouble("balance"));
				System.out.println("Account Type: " + rs.getString("account_type"));
				System.out.println("Status: " + rs.getString("status"));
			} else {
				System.out.println(" Account not found.");
			}
		} catch (Exception e) {
			System.out.println(e);
		}

	}

	@Override
	public void closeAccount(int accountId) {
		try {
			Connection conn = Myconnection.getConnection();

			String sql = "UPDATE accounts SET status = 'CLOSED' WHERE account_id = ?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, accountId);
			int rows = ps.executeUpdate();
			if (rows > 0) {
				System.out.println(" Account closed successfully.");
			} else {
				System.out.println(" Account not found.");
			}
		} catch (Exception e) {
			System.out.println(e);
		}

	}

	@Override
	public List<String> getMiniStatement(int accountNumber) {
		List<String> transactions = new ArrayList<>();

		try {
			Connection conn = Myconnection.getConnection();
			String sql = "SELECT type, amount, transaction_date FROM transactions "
					+ "WHERE account_id = ? ORDER BY transaction_date DESC LIMIT 5";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, accountNumber);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				String type = rs.getString("type");
				double amount = rs.getDouble("amount");
				Timestamp date = rs.getTimestamp("transaction_date");

				transactions.add(type + " | ₹" + amount + " | " + date.toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return transactions;
	}
}
