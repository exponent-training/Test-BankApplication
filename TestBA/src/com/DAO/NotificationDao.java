package com.DAO;

import java.util.List;

import com.Entity.Notification;

public interface NotificationDao {

	void addNotification(int userId, String message);

	List<Notification> getNotifications(int userId);

}
