
package com.kodewala.ecommerce.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kodewala.ecommerce.model.Order;

public class OrderRepository {

	private Map<Integer, List<Order>> orderMap = new HashMap<>();

	private static int nextOrderId = 1;

	public int generateOrderId() {
		return nextOrderId++;
	}

	public void saveOrder(int customerId, Order order) {

		orderMap.computeIfAbsent(customerId, id -> new ArrayList<>()).add(order);
	}

	public List<Order> getOrdersByCustomerId(int customerId) {

		return orderMap.getOrDefault(customerId, new ArrayList<>());
	}

	public Order getOrderById(int customerId, int orderId) {

		return getOrdersByCustomerId(customerId).stream().filter(order -> order.getOrderId() == orderId).findFirst()
				.orElse(null);
	}

	public Map<Integer, List<Order>> getAllCustomerOrders() {
		return orderMap;
	}

}
