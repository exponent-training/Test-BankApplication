package com.Dashboards;

import java.util.Scanner;

import com.Service.NotificationService;
import com.Service.NotificationServiceImpl;

public class CustomerDashboard {

	private static Scanner sc = new Scanner(System.in);

	public static void CustomerDashboard() {
		while (true) {
			System.out.println("\n========== Customer Dashboard ==========");
			System.out.println("1. Account Services");
			System.out.println("2. Transaction Services");
			System.out.println("3. Loan Services");
			System.out.println("4. Card Services");
			System.out.println("5. View Notifications");
			System.out.println("6. View Profile");
			System.out.println("7. Logout");
			System.out.print("Enter your choice: ");

			int choice = sc.nextInt();
			sc.nextLine(); // consume newline

			switch (choice) {
			case 1:
				AccountServiceDashboard.AccountServices();
				break;
			case 2:
				TransactionServiceDashboard.TransactionService();
				break;
			case 3:
//				loanServices();
				break;
			case 4:
//				cardServices();
				break;
			case 5:
				NotificationService ns = new NotificationServiceImpl();
				System.out.println("ENter the User id :- ");
				int uid = sc.nextInt();
				ns.viewNotifications(uid);

				break;
			case 6:
//				viewProfile();
				break;
			case 7:
				System.out.println("Logging out...");
				return; // exits customer dashboard loop
			default:
				System.out.println(" Invalid choice. Please try again.");
			}
		}
	}
}
