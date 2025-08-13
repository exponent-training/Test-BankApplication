package com.Controller;

import java.util.Scanner;

import com.Dashboards.AccountServiceDashboard;
import com.Entity.User;
import com.Service.UserService;
import com.Service.UserServiceIMPL;

public class HomeController {

	private static Scanner sc = new Scanner(System.in);
	private static UserService us = new UserServiceIMPL();

	public static void main(String[] args) {

		while (true) {
			MainMenu();
		}
	}

	private static void MainMenu() {

		System.out.println("\n Main Menu (Landing Page)");
		System.out.println("====================================");
		System.out.println("      Welcome to Exponent Bank");
		System.out.println("====================================");
		System.out.println("1. Login");
		System.out.println("2. Register (New User)");
		System.out.println("3. Exit");
		System.out.print("\nEnter your choice: ");

		int choice = sc.nextInt();
		sc.nextLine(); // consume newline

		switch (choice) {
		case 1:
			loginFlow();
			break;
		case 2:
			registerFlow();
			break;
		case 3:
			System.out.println("Thank you for visiting. Goodbye!");
			System.exit(0);
		default:
			System.out.println("Invalid choice. Try again.");
		}

	}

	private static void registerFlow() {

		System.out.println("Enter the UserName :- ");
		String username = sc.nextLine();
		System.out.println("Enter the Password :- ");
		String password = sc.nextLine();

		boolean result = us.registerUser(username, password);
		if (result) {
			System.out.println("User Already Exist");
		} else {
			System.out.println(" User Registerd!!");
		}

	}

	private static void loginFlow() {
		System.out.println("Enter the UserName :- ");
		String username = sc.nextLine();
		System.out.println("Enter the Password :- ");
		String password = sc.nextLine();
		User user = us.Login(username, password);

		if (user != null) {
			String role = user.getRole();

			switch (role) {
			case "Customer":
				CustomerDashboard();
				break;
			case "Manager":
				ManagerDashboard();
				break;
			case "Admin":
				AdminDashboard();
				break;
			default:
				System.out.println("Role is invalid");
				break;
			}
		} else {
			System.out.println("Credentials Invalid");
		}

	}

	private static void AdminDashboard() {
		System.out.println("This is Admin-Dashboard");
		com.Dashboards.AdminDashboard.AdminServices();

	}

	private static void ManagerDashboard() {
		System.out.println("This is Manager-Dashboard");

	}

	private static void CustomerDashboard() {

		System.out.println("This is Customer-Dashboard");

		com.Dashboards.CustomerDashboard.CustomerDashboard();
	}

}
