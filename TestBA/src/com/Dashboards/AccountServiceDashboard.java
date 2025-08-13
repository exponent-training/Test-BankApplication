package com.Dashboards;

import java.util.Scanner;

import com.Service.AccountService;
import com.Service.AccountServiceImpl;

public class AccountServiceDashboard {

	private static Scanner sc = new Scanner(System.in);
	private static AccountService as = new AccountServiceImpl();

	public static void AccountServices() {

		while (true) {
			System.out.println("\n--- Account Services ---");
			System.out.println("1. View Account Balance");
			System.out.println("2. View Account Details");
			System.out.println("3. Open New Account");
			System.out.println("4. Mini-Statement");
			System.out.println("5. Close Account");
			System.out.println("6. Get Bank Statements");
			System.out.println("7. Back");
			System.out.print("Choose an option: ");

			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				System.out.println("Enter the account id :- ");
				int accountId = sc.nextInt();
				as.viewBalance(accountId);
				break;
			case 2:

				System.out.println("Enter the account id :- ");
				int accnid = sc.nextInt();
				as.viewDetails(accnid);

				break;
			case 3:
				System.out.println("Enter the User id :- ");
				int userId = sc.nextInt();
				System.out.print("Enter new account number: ");
				String accNum = sc.next();
				System.out.print("Enter initial balance: ");
				double bal = sc.nextDouble();
				System.out.print("Enter account type: ");
				String type = sc.next();
				as.openAccount(userId, accNum, bal, type);

				break;
			case 4:

				System.out.println("Mini-statemtn");
				System.out.println("Enter the Account id :- ");
				int acid1 = sc.nextInt();
				as.viewMiniStatement(acid1);

				break;

			case 5:

				System.out.println("Enter the User id :- ");
				int acid = sc.nextInt();
				as.closeAccount(acid);
				break;
			case 6:
				System.out.println("All bankStatments");
				break;
			case 7:
				return; // Back to Dashboard
			default:
				System.out.println(" Invalid choice. Try again.");
			}
		}
	}
}
