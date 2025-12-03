package com.codegnan.day18;

public class StudentRegistration {
	
	    String name;
	    int rollNo;
	    int grade;

	    StudentRegistration(String name, int rollNo, int grade) throws Exception {
	        if (name == null || name.isEmpty()) throw new Exception("Error: Name cannot be empty");
	        if (rollNo <= 0) throw new Exception("Error: Roll number must be positive");
	        if (grade < 1 || grade > 12) throw new Exception("Error: Grade level must be between 1 and 12");

	        this.name = name;
	        this.rollNo = rollNo;
	        this.grade = grade;
	    }

	    void showProfile() {
	        System.out.println("Name: " + name + ", Roll Number: " + rollNo + ", Grade: " + grade);
	    }
	}

	


