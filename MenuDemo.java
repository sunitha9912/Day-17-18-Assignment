package com.codegnan.day18;

public class MenuDemo {
	
	    public static void main(String[] args) {
	        try {
	            MenuItem item = new MenuItem("Spring Rolls", 5.99, "Appetizer");
	            item.displayItem();
	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	    }
	}

