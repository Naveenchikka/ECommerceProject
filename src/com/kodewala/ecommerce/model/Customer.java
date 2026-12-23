package com.kodewala.ecommerce.model;

public class Customer extends User {

	private int customerId;
	private String customerName;
	private String email;
	private String mobileNo;
	private String password;
	private String address;
	

	public Customer(int customerId, String customerName, String email, String mobileNo, String password, String address) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.email = email;
		this.mobileNo = mobileNo;
		this.password = password;
		this.address = address;
	}

	public Customer(int customerId, String password) {
		super();
	}

	public Customer() {
		super();
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getPassword() {
		return password;
	}

	@Override
	public String toString() {
		return "Customer [customerId=" + customerId + ", customerName=" + customerName + ", email=" + email
				+ ", mobileNo=" + mobileNo + ", password=" + password + ", address=" + address + "]";
	}
	
}
