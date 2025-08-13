package com.Service;

import java.util.Scanner;

import com.DAO.AdminDao;
import com.DAO.AdminDaoimpl;

public class AdminServiceImpl implements AdminService {

	private static AdminDao adminDAO = new AdminDaoimpl();
	private Scanner sc = new Scanner(System.in);

	@Override
	public void viewAllUsers() {
		adminDAO.getAllUsers();

	}

	@Override
	public void viewAllAccounts() {
		adminDAO.getAllAccounts();

	}

	@Override
	public void updateUserRoles() {
		System.out.println("\n--- Manage Roles ---");
		adminDAO.getAllUsers();

		System.out.print("Enter User ID to update role: ");
		int userId = sc.nextInt();
		sc.nextLine(); // clear buffer

		System.out.print("Enter new role (ADMIN / USER / MANAGER): ");
		String newRole = sc.nextLine().toUpperCase();

		boolean success = adminDAO.updateUserRole(userId, newRole);
		if (success) {
			System.out.println(" Role updated successfully.");
		} else {
			System.out.println(" Failed to update role.");
		}

	}

}
