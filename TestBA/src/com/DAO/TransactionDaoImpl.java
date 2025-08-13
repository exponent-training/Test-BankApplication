package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.Entity.Transaction;

public class TransactionDaoImpl implements TransactionDao {

	private static NotificationDao nd = new NotificationDaoImpl();

	@Override
	public void deposit(int accountId, double amount) {
		try {
			Connection conn = Myconnection.getConnection();

			String sql1 = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";
			PreparedStatement updateBalance = conn.prepareStatement(sql1);
			updateBalance.setDouble(1, amount);
			updateBalance.setInt(2, accountId);
			updateBalance.executeUpdate();

			String sql2 = "INSERT INTO transactions (account_id, type, amount, transaction_date, description) VALUES (?, 'Deposit', ?, NOW(), ?)";
			PreparedStatement insertTxn = conn.prepareStatement(sql2);
			insertTxn.setInt(1, accountId);
			insertTxn.setDouble(2, amount);
			insertTxn.setString(3, "Money deposited");
			insertTxn.executeUpdate();

			String sql3 = "select user_id,account_number from accounts where account_id =?";
			PreparedStatement select = conn.prepareStatement(sql3);
			select.setInt(1, accountId);

			ResultSet rs = select.executeQuery();
			int userid = 0;
//			double balance = 0;
			int account_number = 0;
			while (rs.next()) {
				userid = rs.getInt("user_id");
//				balance = rs.getDouble("balance");
				account_number = rs.getInt("account_number");
			}
			nd.addNotification(userid, amount + " Money is deposited to your bank account " + account_number);

		} catch (Exception e) {
			System.out.println(e);
		}

	}

	@Override
	public boolean withdraw(int accountId, double amount) {

		try {
			Connection conn = Myconnection.getConnection();

			String sql1 = "SELECT balance FROM accounts WHERE account_id = ?";
			PreparedStatement checkBalance = conn.prepareStatement(sql1);
			checkBalance.setInt(1, accountId);
			ResultSet rs = checkBalance.executeQuery();
			if (rs.next() && rs.getDouble("balance") >= amount) {

				String sql2 = "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";
				PreparedStatement updateBalance = conn.prepareStatement(sql2);
				updateBalance.setDouble(1, amount);
				updateBalance.setInt(2, accountId);
				updateBalance.executeUpdate();

				String sql3 = "INSERT INTO transactions (account_id, type, amount, transaction_date, description) VALUES (?, 'Withdraw', ?, NOW(), ?)";
				PreparedStatement insertTxn = conn.prepareStatement(sql3);
				insertTxn.setInt(1, accountId);
				insertTxn.setDouble(2, amount);
				insertTxn.setString(3, "Money withdrawn");
				insertTxn.executeUpdate();

				String sql4 = "select user_id,account_number from accounts where account_id=?";
				PreparedStatement select = conn.prepareStatement(sql4);
				select.setInt(1, accountId);

				ResultSet rs1 = select.executeQuery();
				int userid = 0;
//				double balance = 0;
				int account_number = 0;
				while (rs1.next()) {
					userid = rs1.getInt("user_id");
//					balance = rs1.getDouble("balance");
					account_number = rs1.getInt("account_number");
				}
				nd.addNotification(userid, amount + " Money is deducted from your bank account " + account_number);

				return true;

			} else {
				return false;
			}

		} catch (Exception e) {
			System.out.println(e);
			return false;
		}

	}

	@Override
	public List<Transaction> getTransactionHistory(int accountId) {

		List<Transaction> list = new ArrayList<>();

		try {
			Connection conn = Myconnection.getConnection();

			String sql1 = "SELECT * FROM transactions WHERE account_id = ? ORDER BY transaction_date  DESC";
			PreparedStatement stmt = conn.prepareStatement(sql1);
			stmt.setInt(1, accountId);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				Transaction t = new Transaction();
				t.setTransactionId(rs.getInt("id"));
				t.setAccountId(rs.getInt("account_id"));
				t.setType(rs.getString("type"));
				t.setAmount(rs.getDouble("amount"));
				t.setDateTime(rs.getTimestamp("transaction_date").toLocalDateTime());
				t.setDescription(rs.getString("description"));
				list.add(t);
			}

		} catch (Exception e) {
			System.out.println(e);
		}
		return list;

	}
}
