package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminDaoimpl implements AdminDao {

	@Override
	public void getAllUsers() {
		try {
			Connection conn = Myconnection.getConnection();
			String query = "SELECT * FROM users";

			PreparedStatement ps = conn.prepareStatement(query);
			ResultSet rs = ps.executeQuery();

			System.out.println("\n--- All Users ---");
			while (rs.next()) {
				System.out.println("User ID: " + rs.getInt("user_id") + " | Name: " + rs.getString("username")
						+ " | Password: " + rs.getString("upassword") + " | Role: " + rs.getString("urole"));

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public void getAllAccounts() {
		try {
			Connection conn = Myconnection.getConnection();
			String query = "SELECT * FROM accounts";

			PreparedStatement ps = conn.prepareStatement(query);
			ResultSet rs = ps.executeQuery();

			System.out.println("\n--- All Accounts ---");
			while (rs.next()) {
				System.out.println("Acc No: " + rs.getInt("account_number") + " | User ID: " + rs.getInt("user_id")
						+ " | Balance: " + rs.getDouble("balance"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public boolean updateUserRole(int userId, String newRole) {
		try {
			Connection conn = Myconnection.getConnection();
			String sql = "UPDATE users SET urole = ? WHERE user_id = ?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, newRole);
			ps.setInt(2, userId);
			int updated = ps.executeUpdate();
			return updated > 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
}
