
package com.kodewala.ecommerce.model;

import java.time.LocalDateTime;
import java.util.List;

public class Order {

    private int orderId;
    private int customerId;
    private List<CartItem> cartItems;
    private double orderAmount;
    private OrderStatus orderStatus;
    private LocalDateTime orderDate;
    
	public Order(int orderId, int customerId, List<CartItem> cartItems, double orderAmount, OrderStatus orderStatus,
			LocalDateTime orderDate) {
		super();
		this.orderId = orderId;
		this.customerId = customerId;
		this.cartItems = cartItems;
		this.orderAmount = orderAmount;
		this.orderStatus = orderStatus;
		this.orderDate = orderDate;
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public List<CartItem> getCartItems() {
		return cartItems;
	}

	public void setCartItems(List<CartItem> cartItems) {
		this.cartItems = cartItems;
	}

	public double getOrderAmount() {
		return orderAmount;
	}

	public void setOrderAmount(double orderAmount) {
		this.orderAmount = orderAmount;
	}

	public OrderStatus getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(OrderStatus orderStatus) {
		this.orderStatus = orderStatus;
	}

	public LocalDateTime getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(LocalDateTime orderDate) {
		this.orderDate = orderDate;
	}

	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", orderAmount=" + orderAmount + ", orderStatus=" + orderStatus
				+ ", orderDate=" + orderDate + "]";
	}

    
}
