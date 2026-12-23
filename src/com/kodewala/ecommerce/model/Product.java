package com.kodewala.ecommerce.model;

public class Product {

	private int productId;
	private String productName;
	private String productCategory;
	private int productPrice;
	private int productQuantity;
	private String productBrand;

	public Product(int productId, String productName, String productCategory, int productPrice, int productQuantity,
			String productBrand) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.productCategory = productCategory;
		this.productPrice = productPrice;
		this.productQuantity = productQuantity;
		this.productBrand = productBrand;
	}


	public int getProductId() {
		return productId;
	}


	public void setProductId(int productId) {
		this.productId = productId;
	}


	public String getProductName() {
		return productName;
	}


	public void setProductName(String productName) {
		this.productName = productName;
	}


	public String getProductCategory() {
		return productCategory;
	}


	public void setProductCategory(String productCategory) {
		this.productCategory = productCategory;
	}


	public int getProductPrice() {
		return productPrice;
	}


	public void setProductPrice(int productPrice) {
		this.productPrice = productPrice;
	}


	public int getProductQuantity() {
		return productQuantity;
	}
	

	public void setProductQuantity(int productQuantity) {
		this.productQuantity = productQuantity;
	}


	public String getProductBrand() {
		return productBrand;
	}


	public void setProductBrand(String productBrand) {
		this.productBrand = productBrand;
	}


	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + ", productCategory="
				+ productCategory + ", productPrice=" + productPrice + ", productQuantity=" + productQuantity
				+ ", productBrand=" + productBrand + "]";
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
