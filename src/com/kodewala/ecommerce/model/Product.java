package com.kodewala.ecommerce.model;

public class Product {

	private int productId;
	private String productName;
	private String category;
	private int price;
	private int quantity;
	private String brand;
	
	public Product(int productId, String productName, String category, int price, int quantity, String brand) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.category = category;
		this.price = price;
		this.quantity = quantity;
		this.brand = brand;
	}
	
	/*Admin should be able to:
	1.Add a new product.
	2.View all products.
	3.Search product by ID.
	4.Search products by name.
	5.Search products by category.
	6.Update product price.
	7.Update product quantity.
	8. Delete a product. */
	
}
