package com.codegnan.day18;

public class FitLifeDemo {
	
	    public static void main(String[] args) {
	        try {
	            Workout w = new Workout("Sophie Green", 10000, 500.0);
	            w.displayWorkout();
	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	    }
	}




