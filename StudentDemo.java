package com.codegnan.day18;

public class StudentDemo {
	
	    public static void main(String[] args) {
	        StudentDetails s1 = new StudentDetails();
	        s1.displayDetails();
	        System.out.println("Total: " + s1.calculateTotal());
	        System.out.println("Average: " + s1.calculateAverage());

	        int[] marks2 = {85, 90, 95};
	        StudentDetails s2 = new StudentDetails("Ravi", 101, marks2);
	        s2.displayDetails();
	        System.out.println("Total: " + s2.calculateTotal());
	        System.out.println("Average: " + s2.calculateAverage());
	    }
	}




