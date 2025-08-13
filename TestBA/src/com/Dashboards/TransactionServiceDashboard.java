package com.Dashboards;

import java.util.List;
import java.util.Scanner;

import com.Entity.Transaction;
import com.Service.TransactionService;
import com.Service.TransactionServiceImpl;

public class TransactionServiceDashboard {

	private static Scanner sc = new Scanner(System.in);
	private static TransactionService ts = new TransactionServiceImpl();

	public static void TransactionService() {

		while (true) {
			System.out.println("\n--- Transaction Services ---");
			System.out.println("1. Deposite");
			System.out.println("2. withdraw");
			System.out.println("3. view history");
			System.out.println("4. Back");
			System.out.print("Choose an option: ");

			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				System.out.println("Enter the account id :- ");
				int accountId = sc.nextInt();
				System.out.println("Enter the amount for deposite  :- ");
				double amount = sc.nextInt();
				ts.depositMoney(accountId, amount);
				break;
			case 2:
				System.out.println("Enter the account id :- ");
				int acn = sc.nextInt();
				System.out.println("Enter the amount for withdraw  :- ");
				double am = sc.nextInt();
				boolean result = ts.withdrawMoney(acn, am);
				String result2 = (result) ? "money deducted" : "account id invalid";
				System.out.println(result2);
				break;
			case 3:
				System.out.println("Enter the account id :- ");
				int acni = sc.nextInt();
				List<Transaction> viewTransactionHistory = ts.viewTransactionHistory(acni);
				System.out.println(viewTransactionHistory);
				break;

			case 4:
				return; // Back to Dashboard
			default:
				System.out.println(" Invalid choice. Try again.");
			}
		}
	}
}
