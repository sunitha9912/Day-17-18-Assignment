package com.codegnan.day18;

public class Workout {
	
	    String name;
	    int steps;
	    double calories;

	    Workout(String name, int steps, double calories) throws Exception {
	        if (name.isEmpty()) throw new Exception("Error: Name cannot be empty");
	        if (steps < 0) throw new Exception("Error: Steps must be non-negative");
	        if (calories < 0) throw new Exception("Error: Calories burned must be non-negative");

	        this.name = name;
	        this.steps = steps;
	        this.calories = calories;
	    }

	    void displayWorkout() {
	        System.out.printf("User: %s, Steps: %d, Calories Burned: %.2f%n", name, steps, calories);
	    }
	}

	

