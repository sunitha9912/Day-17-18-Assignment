package com.codegnan.day18;

public class Product {
	
	    String name;
	    double price;
	    int quantity;

	    Product(String name, double price, int quantity) throws Exception {
	        if (name.isEmpty()) throw new Exception("Error: Name cannot be empty");
	        if (price <= 0) throw new Exception("Error: Price must be positive");
	        if (quantity < 0) throw new Exception("Error: Quantity must be non-negative");

	        this.name = name;
	        this.price = price;
	        this.quantity = quantity;
	    }

	    void displayProduct() {
	        System.out.printf("Product: %s, Price: %.2f, Quantity: %d%n", name, price, quantity);
	    }
	}

	

