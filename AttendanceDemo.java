package com.codegnan.day18;

public class AttendanceDemo {
	
	    public static void main(String[] args) {
	        try {
	            Attendance a = new Attendance(101, "Emma Wilson", "Present");
	            a.displayAttendance();
	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	    }
	}


