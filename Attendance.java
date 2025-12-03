package com.codegnan.day18;

public class Attendance {
	
	    int id;
	    String name, status;

	    Attendance(int id, String name, String status) throws Exception {
	        if (id <= 0) throw new Exception("Error: ID must be positive");
	        if (name == null || name.isEmpty()) throw new Exception("Error: Name cannot be empty");
	        if (!status.equals("Present") && !status.equals("Absent"))
	            throw new Exception("Error: Status must be \"Present\" or \"Absent\"");

	        this.id = id;
	        this.name = name;
	        this.status = status;
	    }

	    void displayAttendance() {
	        System.out.println("ID: " + id + ", Name: " + name + ", Status: " + status);
	    }
	}

	



