package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.Entity.Notification;

public class NotificationDaoImpl implements NotificationDao {

	@Override
	public void addNotification(int userId, String message) {

		try {
			Connection conn = Myconnection.getConnection();
			String sql = "INSERT INTO notifications (user_id, message, timestamp) VALUES (?, ?, NOW())";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, userId);
			ps.setString(2, message);
			ps.executeUpdate();

		} catch (Exception e) {
			System.out.println(e);
		}

	}

	@Override
	public List<Notification> getNotifications(int userId) {

		List<Notification> list = new ArrayList<>();
		try {
			Connection conn = Myconnection.getConnection();

			String sql = "SELECT * FROM notifications WHERE user_id = ? ORDER BY timestamp DESC LIMIT 10";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, userId);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Notification n = new Notification();
				n.setId(rs.getInt("id"));
				n.setUserId(rs.getInt("user_id"));
				n.setMessage(rs.getString("message"));
				n.setTimestamp(rs.getTimestamp("timestamp").toLocalDateTime());
				list.add(n);
			}

//			ps.executeUpdate();

		} catch (Exception e) {
			System.out.println(e);
		}

		return list;
	}
}
