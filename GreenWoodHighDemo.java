package com.codegnan.day18;

public class GreenWoodHighDemo {
	
	    public static void main(String[] args) {
	        try {
	            StudentRegistration s = new StudentRegistration("Alice Brown", 101, 10);
	            s.showProfile();
	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	    }
	}



