package com.codegnan.day18;

public class ZoomCarDemo {
	
	    public static void main(String[] args) {
	        try {
	            Car c = new Car("Toyota", "Camry", 50.0);
	            c.displayCarInfo();
	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	    }
	}


