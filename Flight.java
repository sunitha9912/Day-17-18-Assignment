package com.codegnan.day18;

public class Flight {
	
	    String flightNumber, destination;
	    double fare;

	    Flight(String flightNumber, String destination, double fare) throws Exception {
	        if (flightNumber.isEmpty() || destination.isEmpty())
	            throw new Exception("Error: Flight number and destination cannot be empty");
	        if (fare <= 0) throw new Exception("Error: Fare must be positive");

	        this.flightNumber = flightNumber;
	        this.destination = destination;
	        this.fare = fare;
	    }

	    void displayFlight() {
	        System.out.printf("Flight: %s, Destination: %s, Fare: %.2f%n", flightNumber, destination, fare);
	    }
	}





