package com.codegnan.day18;

public class MenuItem {
	
	    String name, category;
	    double price;

	    MenuItem(String name, double price, String category) throws Exception {
	        if (name.isEmpty() || category.isEmpty()) throw new Exception("Error: Name and Category cannot be empty");
	        if (price <= 0) throw new Exception("Error: Price must be positive");

	        this.name = name;
	        this.price = price;
	        this.category = category;
	    }

	    void displayItem() {
	        System.out.printf("Item: %s, Price: %.2f, Category: %s%n", name, price, category);
	    }
	}

	



