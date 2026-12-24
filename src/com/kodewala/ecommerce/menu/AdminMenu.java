package com.kodewala.ecommerce.menu;

import java.util.Scanner;

import com.kodewala.ecommerce.service.ProductService;
import com.kodewala.ecommerce.repository.CartRepository;
import com.kodewala.ecommerce.repository.OrderRepository;
import com.kodewala.ecommerce.repository.ProductRepository;
import com.kodewala.ecommerce.service.CustomerService;
import com.kodewala.ecommerce.service.OrderService;

public class AdminMenu {

	private final CartRepository cartRepository;
	private final OrderRepository orderRepository;
	private final ProductRepository productRepository;
	
	private final ProductService productService;
	private final CustomerService customerService;
	private final OrderService orderService;

	private final Scanner scanner;

	public AdminMenu(Scanner scanner) {
		this.scanner = scanner;
		
		this.cartRepository = new CartRepository();
		this.orderRepository = new OrderRepository();
		this.productRepository = new ProductRepository();
		
		
		this.productService = new ProductService();
		this.customerService = new CustomerService();
		this.orderService = new OrderService(cartRepository, orderRepository, productRepository);
	}

	public void showMenu() {

		while (true) {

			System.out.println("1. Add Product");
			System.out.println("2. View Products");
			System.out.println("3. Search Product");
			System.out.println("4. Update Product");
			System.out.println("5. Delete Products");
			System.out.println("6. View Customers");
			System.out.println("7. View All Orders");
			System.out.println("8. Back to Main Menu\n");

			int choice = scanner.nextInt();

			switch (choice) {

			case 1:
				productService.addProduct();
				break;

			case 2:
				productService.displayProducts();
				break;

			case 3: productService.searchProduct("Admin");
				break;

			case 4:
				productService.updateProduct();
				break;

			case 5:
				productService.deleteProduct();
				break;

			case 6:
				customerService.displayCustomers();
				break;

			case 7:
				orderService.displayOrders();
				break;

			case 8:
				return;

			default:
				System.out.println("Invalid choice");
			}
		}
	}
}
