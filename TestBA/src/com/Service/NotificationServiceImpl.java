package com.Service;

import java.util.List;

import com.DAO.NotificationDao;
import com.DAO.NotificationDaoImpl;
import com.Entity.Notification;

public class NotificationServiceImpl implements NotificationService {

	private static NotificationDao notificationDAO = new NotificationDaoImpl();

	@Override
	public void sendNotification(int userId, String message) {

		notificationDAO.addNotification(userId, message);
	}

	@Override
	public void viewNotifications(int userId) {

		List<Notification> notifications = notificationDAO.getNotifications(userId);

		System.out.println("\n --- Notifications ---");
		if (notifications.isEmpty()) {
			System.out.println("No notifications available.");
		} else {
			for (Notification n : notifications) {
				System.out.println(n.getTimestamp() + " - " + n.getMessage());
			}
		}

	}
}
