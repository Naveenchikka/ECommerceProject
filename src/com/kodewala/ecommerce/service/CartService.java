

package com.kodewala.ecommerce.service;

import java.util.List;
import java.util.Scanner;

import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.CartRepository;
import com.kodewala.ecommerce.repository.ProductRepository;

import java.util.List;
import java.util.Scanner;

import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.CartRepository;
import com.kodewala.ecommerce.repository.ProductRepository;

public class CartService {

    private CartRepository cartRepository;
    private ProductRepository productRepository = new ProductRepository();

    private Scanner scanner = new Scanner(System.in);

    public CartService(CartRepository cartRepository) {
    	this.cartRepository = cartRepository;
    }
    
    public void addToCart(int customerId) {
    	
        System.out.println("Enter product ID");
        int productId = scanner.nextInt();

        Product product = productRepository.getProductById(productId);

            try {
            	if (product == null) {
                throw new ProductNotFoundException(
                        "Product not found");
            	}
            } catch (ProductNotFoundException e) {
                System.out.println(e.getMessage());
                return;
            }

        CartItem existingItem =
                cartRepository.getCartItemById(customerId, productId);

        if (existingItem != null) {

            existingItem.setQuantity(existingItem.getQuantity() + 1);

            existingItem.setTotalPrice(
                    existingItem.getPrice() * existingItem.getQuantity());

            System.out.println("Quantity increased successfully");
            return;
        }

        CartItem newItem = new CartItem();

        newItem.setProductId(product.getProductId());
        newItem.setProductName(product.getProductName());
        newItem.setPrice(product.getProductPrice());
        newItem.setQuantity(1);
        newItem.setTotalPrice(product.getProductPrice());

        cartRepository.addCartItem(customerId, newItem);

        System.out.println("Item added successfully");
    }

    public void viewCart(int customerId) {

        List<CartItem> cartItems =
                cartRepository.getCartItems(customerId);

        if (cartItems.isEmpty()) {
            System.out.println("Your cart is empty");
            return;
        }

        System.out.println("Cart Items");

        for (CartItem item : cartItems) {
            System.out.println(item.toString());
        }
    }

    public void removeFromCart(int customerId) {

        System.out.println("Enter product ID");
        int productId = scanner.nextInt();

        CartItem existingItem =
                cartRepository.getCartItemById(customerId, productId);

        if (existingItem == null) {
            System.out.println("Product not found in your cart");
            return;
        }

        while (true) {

            System.out.println("\n1. Remove entire product");
            System.out.println("2. Increase quantity");
            System.out.println("3. Decrease quantity");
            System.out.println("4. Back to menu");

            int choice = scanner.nextInt();

            switch (choice) {

            case 1:
                cartRepository.removeCartItem(customerId, productId);
                System.out.println("Product removed");
                return;

            case 2:
                existingItem.setQuantity(existingItem.getQuantity() + 1);
                existingItem.setTotalPrice(
                        existingItem.getPrice() * existingItem.getQuantity());
                System.out.println("Product Quantity increased");
                break;

            case 3:
                if (existingItem.getQuantity() <= 1) {
                    cartRepository.removeCartItem(customerId, productId);
                    System.out.println("Product removed from cart");
                    return;
                }

                existingItem.setQuantity(existingItem.getQuantity() - 1);
                existingItem.setTotalPrice(
                        existingItem.getPrice() * existingItem.getQuantity());

                System.out.println("Product Quantity decreased");
                break;

            case 4:
                return;

            default:
                System.out.println("Invalid option");
            }
        }
    }
}
