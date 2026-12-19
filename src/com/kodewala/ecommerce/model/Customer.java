package com.kodewala.ecommerce.model;

public class Customer {

	private int customerId;
	private String customerName;
	private String email;
	private String mobileNo;
	private String address;
	private String brand;
	
	public Customer(int customerId, String customerName, String email, String mobileNo, String address, String brand) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.email = email;
		this.mobileNo = mobileNo;
		this.address = address;
		this.brand = brand;
	}
	
}
