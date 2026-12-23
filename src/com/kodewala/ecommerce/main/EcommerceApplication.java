package com.kodewala.ecommerce.main;

import java.util.Scanner;

import com.kodewala.ecommerce.menu.AdminMenu;
import com.kodewala.ecommerce.menu.CustomerMenu;

public class EcommerceApplication {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		AdminMenu adminMenu = new AdminMenu(scanner);
		CustomerMenu customerMenu = new CustomerMenu(scanner);

		System.out.println("Welcome to Ecommerce Application");

		while (true) {

			System.out.println("1. Admin");
			System.out.println("2. Customer");
			System.out.println("3. Exit");

			int option = scanner.nextInt();

			switch (option) {

			case 1:
				adminMenu.showMenu();
				break;
			case 2:
				customerMenu.showMenu();
				break;
			case 3:
				System.out.println("Thank you!");
				scanner.close();
				return;
			default:
				System.out.println("Invalid choice");
			}
		}
	}
}
