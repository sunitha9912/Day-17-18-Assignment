package com.codegnan.day18;

public class Car {
	
	    String brand, model;
	    double pricePerDay;

	    Car(String brand, String model, double pricePerDay) throws Exception {
	        if (brand.isEmpty() || model.isEmpty()) throw new Exception("Error: Brand and Model cannot be empty");
	        if (pricePerDay <= 0) throw new Exception("Error: Rental price must be positive");

	        this.brand = brand;
	        this.model = model;
	        this.pricePerDay = pricePerDay;
	    }

	    void displayCarInfo() {
	        System.out.printf("Brand: %s, Model: %s, Price per Day: %.2f%n", brand, model, pricePerDay);
	    }
	}


