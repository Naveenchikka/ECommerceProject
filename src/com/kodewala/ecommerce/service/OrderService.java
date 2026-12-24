package com.kodewala.ecommerce.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import com.kodewala.ecommerce.exception.InsufficientStockException;
import com.kodewala.ecommerce.exception.OrderNotFoundException;
import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Order;
import com.kodewala.ecommerce.model.OrderStatus;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.CartRepository;
import com.kodewala.ecommerce.repository.OrderRepository;
import com.kodewala.ecommerce.repository.ProductRepository;

public class OrderService {

	private OrderRepository orderRepository;
	private CartRepository cartRepository;
	private ProductRepository productRepository;
	
	Scanner scanner = new Scanner(System.in);

	public OrderService(CartRepository cartRepository, OrderRepository orderRepository, ProductRepository productRepository) {
		this.cartRepository = cartRepository;
		this.orderRepository = orderRepository;
		this.productRepository = productRepository;
	}
	
	public void displayOrders() {
		// TODO Auto-generated method stub
		Map<Integer,List<Order>> allOrders = orderRepository.getAllCustomerOrders();
		
		if(allOrders.isEmpty()) {
			System.out.println("No customer orders found");
			return;
		}
		
		System.out.println("===== ALL CUSTOMER ORDERS ====");
		
		for (Map.Entry<Integer, List<Order>> entry : allOrders.entrySet()) {
			int customerId = entry.getKey();
			
			List<Order> orders = entry.getValue();
			
			System.out.println("\nCustomer ID: " + customerId);
			
			for(Order order : orders) {
				System.out.println(order);
			}
		}
	}

	public void placeOrder(int customerId) {
		// TODO Auto-generated method stub
		
		List<CartItem> cartItems = cartRepository.getCartItems(customerId);
		if (cartItems.isEmpty()) {
            System.out.println("Your cart is empty");
            return;
        }
		
		System.out.println("\nOrder Summary");

        double orderAmount = 0;

		 for (CartItem item : cartItems) {
			 
			    Product product = productRepository.getProductById(item.getProductId());
			    
			    try {
					if (product == null) {
						throw new ProductNotFoundException(item.getProductName() + " not found.");
					}
					else if(product.getProductQuantity() <= item.getQuantity())
					{
						throw new InsufficientStockException(item.getProductName() + " has insufficient stock");
					}
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
			    
	            System.out.println(item.toString());
	            orderAmount += item.getTotalPrice();
	        }
		 
		 System.out.println("Total Order Amount: " + orderAmount);
	     System.out.println("\nConfirm order? (Y/N)");

	     String confirmation = scanner.nextLine();

			if (confirmation.equalsIgnoreCase("Y")) {
				
				int orderId = orderRepository.generateOrderId();
				
				Order order = new Order(orderId,
						customerId, cartItems, orderAmount, OrderStatus.PLACED, LocalDateTime.now());
				orderRepository.saveOrder(customerId, order);
				cartItems.clear();
				System.out.println("Order placed successfully!");
	            System.out.println("Order ID: " + orderId);
	            System.out.println("Order Status: " + order.getOrderStatus());
			} else {
	            System.out.println("Order placement cancelled");
			}
	}

	public void viewMyOrders(int customerId) {
		// TODO Auto-generated method stub
		 List<Order> orders = orderRepository.getOrdersByCustomerId(customerId);
		
		 try {
			 if (orders.isEmpty()) {
		            throw new OrderNotFoundException("No orders found");
		        }
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return;
		}
		 
		 System.out.println("\nMy Orders");

	        for (Order order : orders) {
	        	System.out.println(order.toString());
	        }
	}

	public void cancelOrder(int customerId) {
		// TODO Auto-generated method stub
		System.out.println("Enter Order Id to Cancel");
		
		int orderId = scanner.nextInt();
		scanner.nextLine();
		
		Order order = orderRepository.getOrderById(customerId, orderId);
		
		if (order == null) {
            System.out.println("Order not found");
            return;
        }

        OrderStatus status = order.getOrderStatus();
        
        if(status == OrderStatus.CANCELLED) {
        	System.out.println("\nOrder Already Cancelled");
        	return;
        }
        
        if(status == OrderStatus.SHIPPED || status == OrderStatus.DELIVERED) {
        	System.out.println("Cannot cancel an order that is shipped or delivered");
        	return;
        }
        
        order.setOrderStatus(OrderStatus.CANCELLED);
        
        System.out.println("Order Cancelled Successfully");
	}

}
