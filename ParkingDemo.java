package com.codegnan.day18;

public class ParkingDemo {
	    public static void main(String[] args) {
	        try {
	            Vehicle v = new Vehicle("Car", "ABC123", 4);
	            v.displayVehicle();
	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	    }
	}




