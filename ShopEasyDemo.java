package com.codegnan.day18;

public class ShopEasyDemo {
	

	    public static void main(String[] args) {
	        try {
	            Product p = new Product("Laptop", 999.99, 5);
	            p.displayProduct();
	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	    }
	}



