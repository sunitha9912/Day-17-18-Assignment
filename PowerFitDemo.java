package com.codegnan.day18;



public class PowerFitDemo {
	
	    public static void main(String[] args) {
	        try {
	            Membership m = new Membership("Tom Wilson", "Premium", 50.0);
	            m.displayMembership();
	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	    }
	}




