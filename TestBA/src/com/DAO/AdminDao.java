package com.DAO;

public interface AdminDao {

	void getAllUsers();

	void getAllAccounts();

	boolean updateUserRole(int userId, String newRole);

}
