package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.Entity.User;

public class UserDaoDbImpl implements UserDAO {

	@Override
	public User getUser(String username) {

		try {
			Connection conn = Myconnection.getConnection();
			String sql = "SELECT username, upassword, urole FROM users WHERE username = ?";

			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, username);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				User user = new User();
				user.setUsername(rs.getString("username"));
				user.setPassword(rs.getString("upassword"));
				user.setRole(rs.getString("urole"));
				return user;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null; // if not found

	}

	@Override
	public boolean userAlreadyExist(String username) {
		try {
			Connection conn = Myconnection.getConnection();
			String sql = "SELECT 1 FROM users WHERE username = ?";

			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, username);
			ResultSet rs = ps.executeQuery();
			return rs.next(); // if row exists

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public void addUser(User user) {
		try {
			Connection conn = Myconnection.getConnection();
			String sql = "INSERT INTO users (username, upassword, urole) VALUES (?, ?, ?)";

			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, user.getUsername());
			ps.setString(2, user.getPassword());
			ps.setString(3, user.getRole());

			int rows = ps.executeUpdate();
			if (rows > 0) {
				System.out.println("User added successfully!");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
