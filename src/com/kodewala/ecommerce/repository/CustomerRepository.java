package com.kodewala.ecommerce.repository;

import java.util.HashMap;
import java.util.Map;

import com.kodewala.ecommerce.exception.InvalidCredentialsException;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.LoginResponse;
import com.kodewala.ecommerce.model.Product;

public class CustomerRepository {

	static Map<Integer, Customer> cusMap = new HashMap<Integer, Customer>();
	static int nextCustomerId = 1;

	static {
		cusMap.put(nextCustomerId,
				new Customer(nextCustomerId++, "Rohan", "xyz@gmail.com", "98678956", "PsWd", "BNGLR"));
		cusMap.put(nextCustomerId, new Customer(nextCustomerId++, "Virat", "mno@gmail.com", "89745678", "dtgv", "KLK"));
		cusMap.put(nextCustomerId,
				new Customer(nextCustomerId++, "Rohan", "xyz@gmail.com", "73458986", "jklmno", "MUM"));
	}

	public LoginResponse logIn(String customerName, String password) {

		try {
			System.out.println("Logging You In...\n");

			for (Customer customer : cusMap.values()) {

				if (customer.getCustomerName().equals(customerName) && customer.getPassword().equals(password)) {

					System.out.println("Login Verified");

					return new LoginResponse(true, customer.getCustomerId());
				}
			}

			throw new InvalidCredentialsException("\nInvalid Credentials, Login Failed.");
		} catch (Exception e) {
			e.getMessage();
			System.out.println("Please enter the right details\n");

			return new LoginResponse(false, 0);
		}

	}

	public boolean register(Customer customer) {
		boolean registerSuccess = false;

		for (Customer element : cusMap.values()) {
			if (element.getCustomerName().equals(customer.getCustomerName())
					&& element.getPassword().equals(customer.getPassword())) {
				System.out.println("Already registered");
				System.out.println("Please log in");
				return registerSuccess;
			}
		}

		int customerId = nextCustomerId++;
		cusMap.put(customerId, customer);
		registerSuccess = true;
		return registerSuccess;
	}

	public void displayCustomers() {
		if (cusMap.size() <= 0) {
			System.out.println("No customers in the database");
			return;
		}
		System.out.println("Customers List");

		for (Map.Entry<Integer, Customer> entry : cusMap.entrySet()) {
			Customer customer = entry.getValue();
			System.out.println(customer.toString());
		}
	}
}
