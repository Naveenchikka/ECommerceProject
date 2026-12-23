package com.kodewala.ecommerce.service;

import java.util.Scanner;

import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.LoginResponse;
import com.kodewala.ecommerce.repository.CustomerRepository;

public class CustomerService {

    private CustomerRepository cusRepo = new CustomerRepository();

    Scanner scanner = new Scanner(System.in);
    
    public LoginResponse logIn() {
        System.out.println("Loggin In");
        System.out.println("Enter username");
        String customerName = scanner.nextLine();
        System.out.println("Enter password");
        String password = scanner.nextLine();
        return cusRepo.logIn(customerName,password);
    }

    public void logOut() {
        System.out.println("Placing order");
    }

	public boolean register() {
        System.out.println("Enter details to register");
        System.out.println("Enter your name");
        String customerName = scanner.nextLine();
        System.out.println("Enter your email");
        String email = scanner.nextLine();
        System.out.println("Enter your mobileNo");
        String mobileNo = scanner.nextLine();
        System.out.println("Create password");
        String password = scanner.nextLine();
        System.out.println("Enter your address");
        String address = scanner.nextLine();
        
        Customer customer = new Customer(1, customerName, email, mobileNo, password, address);
        return cusRepo.register(customer);
    }

	public void addToCart() {
        System.out.println("Adding product to cart");
    }

    public void placeOrder() {
        System.out.println("Placing order");
    }

	public void cancelOrder() {
        System.out.println("Placing order");
    }
	
	public void deleteFromCart() {
        System.out.println("Adding product to cart");
    }

    public void viewCart() {
        System.out.println("Placing order");
    }

	public void calculateCartTotalVale() {
        System.out.println("Adding product to cart");
    }

    public void clearCart() {
        System.out.println("Placing order");
    }

	public void displayCustomers() {
		cusRepo.displayCustomers();
	}

}
