package com.kodewala.ecommerce.repository;

import java.util.ArrayList;
import java.util.List;
import com.kodewala.ecommerce.model.Product;

import java.util.ArrayList;
import java.util.List;
import com.kodewala.ecommerce.model.Product;

public class ProductRepository {

	static List<Product> productList = new ArrayList<Product>();
	static int nextProductId = 1;
	
	static {
		productList.add(new Product(nextProductId++, "iPhone 16", "Electronics", 70000, 10, "Apple"));
		productList.add(new Product(nextProductId++, "Samsung Galaxy S25", "Electronics", 80000, 15, "Samsung"));
		productList.add(new Product(nextProductId++, "Dell Laptop", "Computer", 65000, 8, "Dell"));
		productList.add(new Product(nextProductId++, "HP Laptop", "Computer", 55000, 12, "HP"));
		productList.add(new Product(nextProductId++, "Sony Headphones", "Audio", 5000, 20, "Sony"));
		productList.add(new Product(nextProductId++, "Logitech Mouse", "Accessories", 1200, 25, "Logitech"));
		productList.add(new Product(nextProductId++, "Mechanical Keyboard", "Accessories", 3500, 18, "Redragon"));
		productList.add(new Product(nextProductId++, "Samsung Monitor", "Computer", 15000, 7, "Samsung"));
		productList.add(new Product(nextProductId++, "JBL Speaker", "Audio", 4000, 14, "JBL"));
		productList.add(new Product(nextProductId++, "iPhone 17 pro", "Electronics", 100000, 0, "Apple"));
	}
	
	public void addProduct(Product product) {
		int productId = nextProductId++;
			product.setProductId(productId);
	        productList.add(product);
	}
	
	public Product getProductById(int productId) {

	    for (Product product : productList) {
	        if (product.getProductId() == productId) {
	            return product;
	        }
	    }

	    return null;
	}
	
	public void displayProducts() {
		if(productList.size() <= 0) {
			System.out.println("No products in the inventory");
			return;
		}
		System.out.println("Products List");
		for (Product product : productList) {
			System.out.println("productID: "+ product.getProductId() + " productName: " + product.getProductName() + " Catagory: " + product.getProductCategory() + " Price: " + product.getProductPrice() + " quantity: " + product.getProductQuantity() + " brand: " + product.getProductBrand());
		}
	}

	/*
	 * public Product searchProductById(int productId) {
	 * 
	 * for (Product product : productList) { if (product.getProductId() ==
	 * productId) { return product; } }
	 * 
	 * return null; }
	 */

	public List<Product> searchProductByName(String name) {
		List<Product> resultList = new ArrayList<>();
		for (Product product : productList) {
			String productName = product.getProductName();
	        if (productName.equalsIgnoreCase(name) || productName.contains(name)) {
	            resultList.add(product);
	        }
	    }

	    return resultList;
	}

	public List<Product> searchProductByCategory(String category) {
		List<Product> resultList = new ArrayList<>();
		for (Product product : productList) {
	        if (product.getProductCategory().equalsIgnoreCase(category)) {
	            resultList.add(product);
	        }
	    }
	    return resultList;
	}

	public List<Product> searchProductByBrand(String brand) {
		List<Product> resultList = new ArrayList<>();
		for (Product product : productList) {
	        if (product.getProductBrand().equalsIgnoreCase(brand)) {
	            resultList.add(product);
	        }
	    }

	    return resultList;
	}

	public List<Product> searchProductByPriceRange(double minPrice, double maxPrice) {
		List<Product> resultList = new ArrayList<>();
		for (Product product : productList) {
			int price = product.getProductPrice();
	        if (price >= minPrice && price <= maxPrice) {
	            resultList.add(product);
	        }
	    }

	    return resultList;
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

	public void deleteProduct(int productId) {
		
		productList.removeIf(
	        product -> product.getProductId() == productId
	    );
	}
}
