package com.codegnan.day18;

public class SkyHighDemo {
	
	    public static void main(String[] args) {
	        try {
	            Flight f = new Flight("AA123", "New York", 250.0);
	            f.displayFlight();
	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	    }
	}

}
