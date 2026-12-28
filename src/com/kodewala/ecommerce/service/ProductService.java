package com.kodewala.ecommerce.service;

import java.util.List;
import java.util.Scanner;

import com.kodewala.ecommerce.exception.ProductDetailsException;
import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.ProductRepository;

import java.util.List;
import java.util.Scanner;

import com.kodewala.ecommerce.exception.ProductDetailsException;
import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.ProductRepository;

public class ProductService {

	private ProductRepository productRepository = new ProductRepository();

	Scanner scanner = new Scanner(System.in);

	public void addProduct() {
		System.out.println("Enter product details to add");
		System.out.println("productName");
		String productName = scanner.nextLine();
		System.out.println("product catagory");
		String productCatagory = scanner.nextLine();
		System.out.println("product price");
		int productPrice = scanner.nextInt();
		System.out.println("product quantity");
		int productQuantity = scanner.nextInt();
		scanner.nextLine();
		System.out.println("product brand");
		String productBrand = scanner.nextLine();

		try {
			if (productName.isBlank() || productBrand.isBlank() || productCatagory.isBlank() || productQuantity < 0) {
				throw new ProductDetailsException("Please fill in all required fields.");
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.getMessage();
			return;
		}

		Product product = new Product(1, productName, productCatagory, productPrice, productQuantity, productBrand);
		productRepository.addProduct(product);
	}

	public void displayProducts() {
		productRepository.displayProducts();
	}

	public void searchProduct(String userType) {

		System.out.println("Select the search filter:");

		while (true) {

			if (userType.equalsIgnoreCase("admin")) {
				System.out.println("1. Search by ID");
				System.out.println("2. Search by Name");
				System.out.println("3. Search by Category");
				System.out.println("4. Back to Main Menu");
			} else if (userType.equalsIgnoreCase("customer")) {
				System.out.println("1. Search by Name");
				System.out.println("2. Search by Category");
				System.out.println("3. Search by Brand");
				System.out.println("4. Search by Price Range");
				System.out.println("5. Back to Main Menu");
			}

			List<Product> products = null;
			int choice = scanner.nextInt();
			scanner.nextLine();

			try {
				if (userType.equalsIgnoreCase("Admin")) {
					switch (choice) {
					case 1:
						System.out.println("Enter product id to search");
						Product searchedProduct = productRepository.getProductById(scanner.nextInt());
						if (searchedProduct == null) {
							System.out.println("No product found with this ID.");
						} else {
							System.out.println(searchedProduct.toString());
						}
						break;
					case 2:
						System.out.println("Enter product name");
						// scanner.nextLine();
						products = productRepository.searchProductByName(scanner.nextLine());
						if (products.isEmpty()) {
							System.out.println("No products found with this name.");
						} else {
							for (Product product : products) {
								System.out.println(product.toString());
							}
						}
						break;
					case 3:
						System.out.println("Enter product catagory");
						products = productRepository.searchProductByCategory(scanner.nextLine());
						if (products.isEmpty()) {
							throw new ProductNotFoundException("No products found in this category.");
						} else {
							for (Product product : products) {
								System.out.println(product.toString());
							}
						}
						break;
					case 4:
						return;
					default:
						System.out.println("Invalid option");
					}
				} else if (userType.equalsIgnoreCase("Customer")) {
					switch (choice) {
					case 1:
						System.out.println("Enter product name");
						// scanner.nextLine();
						products = productRepository.searchProductByName(scanner.nextLine());
						if (products.isEmpty()) {
							System.out.println("No products found with this name.");
						} else {
							for (Product product : products) {
								System.out.println(product.toString());
							}
						}
						break;
					case 2:
						System.out.println("Enter product catagory");
						products = productRepository.searchProductByCategory(scanner.nextLine());
						if (products.isEmpty()) {
							throw new ProductNotFoundException("No products found in this category.");
						} else {
							for (Product product : products) {
								System.out.println(product.toString());
							}
						}
						break;
					case 3:
						System.out.println("Enter product brand");
						products = productRepository.searchProductByBrand(scanner.nextLine());
						for (Product product : products) {
							System.out.println(product.toString());
						}
						break;
					case 4:
						System.out.println("Enter product price range");
						int minPrice = scanner.nextInt();
						int maxPrice = scanner.nextInt();
						products = productRepository.searchProductByPriceRange(minPrice, maxPrice);
						for (Product product : products) {
							System.out.println(product.toString());
						}
						break;
					case 5:
						return;
					default:
						System.out.println("Invalid option");
					}
				}

			} catch (ProductNotFoundException e) {
				System.out.println(e.getMessage());
			}

			if (choice == 5) {
				break;
			}
		}

	}

	/*
	 * public void addToCart() {
	 * 
	 * }
	 * 
	 * public void viewCart() {
	 * 
	 * }
	 */

	public void updateProduct() {

		System.out.println("Enter Product ID to update:");
		int productId = scanner.nextInt();
		scanner.nextLine();

		Product product = productRepository.getProductById(productId);

		try {
			if (product == null) {
				throw new ProductNotFoundException("Product not found.");
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		System.out.println("Existing Product Details:");
		System.out.println(product);

		System.out.println("\nSelect attribute to update:");
		System.out.println("1. Product Name");
		System.out.println("2. Category");
		System.out.println("3. Price");
		System.out.println("4. Quantity");
		System.out.println("5. Brand");

		int choice = scanner.nextInt();
		scanner.nextLine();

		switch (choice) {

		case 1:
			System.out.println("Enter new product name:");
			product.setProductName(scanner.nextLine());
			break;

		case 2:
			System.out.println("Enter new category:");
			product.setProductCategory(scanner.nextLine());
			break;

		case 3:
			System.out.println("Enter new price:");
			product.setProductPrice(scanner.nextInt());
			break;

		case 4:
			System.out.println("Enter new quantity:");
			product.setProductQuantity(scanner.nextInt());
			break;

		case 5:
			System.out.println("Enter new brand:");
			product.setProductBrand(scanner.nextLine());
			break;

		default:
			System.out.println("Invalid option");
			return;
		}

		System.out.println("Product updated successfully!");
		System.out.println(product);
	}

	public void deleteProduct() {

		System.out.println("Enter Product ID to delete:");
		int productId = scanner.nextInt();
		scanner.nextLine();

		Product product = productRepository.getProductById(productId);

		try {

			if (product == null) {
				throw new ProductNotFoundException("Product not found.");
			}

		} catch (ProductNotFoundException e) {
			System.out.println(e.getMessage());
		}

		System.out.println("Product details:");
		System.out.println(product.toString());

		System.out.println("Are you sure you want to delete this product? (Y/N)");

		String confirmation = scanner.nextLine();

		if (confirmation.equalsIgnoreCase("Y")) {
			productRepository.deleteProduct(productId);
			System.out.println("Product deleted successfully!");
		} else {
			System.out.println("Product deletion cancelled.");
		}

	}

}
