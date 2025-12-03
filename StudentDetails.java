package com.codegnan.day18;

public class StudentDetails {
	
	    String name;
	    int rollNumber;
	    int[] marks;

	    // Default Constructor
	    StudentDetails() {
	        name = "Unknown";
	        rollNumber = 0;
	        marks = new int[]{0, 0, 0};
	    }

	    // Parameterized Constructor
	    StudentDetails(String name, int rollNumber, int[] marks) {
	        this.name = name;
	        this.rollNumber = rollNumber;
	        this.marks = marks;
	    }

	    void displayDetails() {
	        System.out.println("Name: " + name);
	        System.out.println("Roll Number: " + rollNumber);
	        System.out.print("Marks: ");
	        for (int m : marks) System.out.print(m + " ");
	        System.out.println();
	    }

	    int calculateTotal() {
	        int total = 0;
	        for (int m : marks) total += m;
	        return total;
	    }

	    double calculateAverage() {
	        return (double) calculateTotal() / marks.length;
	    }
	}

	

