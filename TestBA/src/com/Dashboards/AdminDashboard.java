package com.Dashboards;

import java.util.Scanner;

import com.Service.AdminService;
import com.Service.AdminServiceImpl;

public class AdminDashboard {

	public static void AdminServices() {
		AdminService adminService = new AdminServiceImpl();
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("\n========== Admin Dashboard ==========");
			System.out.println("1. View All Users");
			System.out.println("2. View All Accounts");
			System.out.println("3. View All Loans");
			System.out.println("4. View All Card Requests");
			System.out.println("5. System Logs & Audits");
			System.out.println("6. Generate Bank-Wide Reports");
			System.out.println("7. Manage Roles (Promote/Demote Users)");
			System.out.println("8. Logout");
			System.out.print("Enter choice: ");
			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				adminService.viewAllUsers();
				break;
			case 2:
				adminService.viewAllAccounts();
				break;
			case 3:
//				adminService.viewAllLoans();
				break;
			case 4:
//				adminService.viewAllCardRequests();
				break;
			case 5:
//				adminService.viewSystemLogs();
				break;
			case 6:
//				adminService.generateBankReports();
				break;
			case 7:
				adminService.updateUserRoles();
				break;
			case 8:
				System.out.println("Logging out...");
				break;
			default:
				System.out.println("Invalid choice!");
			}
		}
	}
}
