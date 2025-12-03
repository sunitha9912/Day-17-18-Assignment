package com.codegnan.day18;

public class Vehicle {
	
	    String type, license;
	    int hours;

	    Vehicle(String type, String license, int hours) throws Exception {
	        if (type.isEmpty() || license.isEmpty()) throw new Exception("Error: Type and License cannot be empty");
	        if (hours < 0) throw new Exception("Error: Hours parked must be non-negative");

	        this.type = type;
	        this.license = license;
	        this.hours = hours;
	    }

	    void displayVehicle() {
	        System.out.println("Type: " + type + ", License: " + license + ", Hours Parked: " + hours);
	    }
	}

	

