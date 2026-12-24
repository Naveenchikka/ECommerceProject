package com.kodewala.ecommerce.menu;

import java.util.Scanner;

import com.kodewala.ecommerce.service.ProductService;
import com.kodewala.ecommerce.model.LoginResponse;
import com.kodewala.ecommerce.repository.CartRepository;
import com.kodewala.ecommerce.repository.OrderRepository;
import com.kodewala.ecommerce.repository.ProductRepository;
import com.kodewala.ecommerce.service.CartService;
import com.kodewala.ecommerce.service.CustomerService;
import com.kodewala.ecommerce.service.OrderService;

public class CustomerMenu {
	
	private final CartRepository cartRepository;
	private final OrderRepository orderRepository;
	private final ProductRepository productRepository;

	private final ProductService productService;
	private final CustomerService customerService;
	private final CartService cartService;
	private final OrderService orderService;
	
	private final Scanner scanner;

	private boolean registerSuccess = false;
	private boolean logInSuccess = false;
	private LoginResponse response = null;

	public CustomerMenu(Scanner scanner) {
		this.scanner = scanner;
		
		this.cartRepository = new CartRepository();
		this.orderRepository = new OrderRepository();
		this.productRepository = new ProductRepository();
		
		this.productService = new ProductService();
		this.customerService = new CustomerService();
		this.cartService = new CartService(cartRepository);
		this.orderService = new OrderService(cartRepository, orderRepository,productRepository);
	}

	public void showMenu() {

		while (true) {

			System.out.println("\nEnter option:");
			
			if (!logInSuccess) {
				//Not Logged In Part
				System.out.println("\n--- GUEST MENU ---");
				
				if (!registerSuccess) {
					System.out.println("1. Register");
				}

			System.out.println("2. Login");
			System.out.println("3. View Products");
            System.out.println("4. Search Product");
            System.out.println("5. Back to Main Menu\n");
            
            int choice = scanner.nextInt();

			switch (choice) {

			case 1:
				if (!registerSuccess) {
                    registerSuccess = customerService.register();
                } else {
                    System.out.println("Already Registered");
                }
                break;
			case 2: while(logInSuccess != true) {
					response = customerService.logIn();
					if(response.isLoggedIn()) {
						logInSuccess = response.isLoggedIn();
					}
					}
	        	break;
			case 3:
				productService.displayProducts();
				break;

			case 4: productService.searchProduct("Customer");
				break;

			case 5: return;
			
			default:
				System.out.println("Invalid choice");
			}
			
		}
			else {  //If Logged In Part
				System.out.println("\n--- CUSTOMER MENU ---");
			
			  System.out.println("1. View Products");
              System.out.println("2. Search Product");
              System.out.println("3. Add Product to Cart");
              System.out.println("4. View Cart");
              System.out.println("5. Remove Product from Cart");
              System.out.println("6. Place Order");
              System.out.println("7. View My Orders");
              System.out.println("8. Cancel Order");
              System.out.println("9. Logout\n");
              
              int customerId = response.getCustomerId();
              int choice = scanner.nextInt();

  			switch (choice) {

  			case 1: productService.displayProducts();
  			        break;

  			case 2: productService.searchProduct("Customer");
				    break;
				    
  			case 3: cartService.addToCart(customerId);
                break;

            case 4: cartService.viewCart(customerId);
                break;

            case 5:cartService.removeFromCart(customerId);
                break;

            case 6:orderService.placeOrder(customerId);
                break;

            case 7: orderService.viewMyOrders(customerId);
                break;

            case 8:orderService.cancelOrder(customerId);
                break;
  			case 9: logInSuccess = false;
  					System.out.println("Logged Out Sucessfully\n");
  					break;
  			default:
  				System.out.println("Invalid choice");
  			}
  			
			}
		}
	  }
	
}
