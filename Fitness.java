package com.codegnan.overloading;
import java.util.*;

public class Fitness {
	
	    int memberId;
	    String exerciseType;

	    // Constructor 1: ID only
	    Fitness(int memberId) {
	        this.memberId = memberId;
	    }

	    // Constructor 2: ID + type
	    Fitness(int memberId, String exerciseType) {
	        this.memberId = memberId;
	        this.exerciseType = exerciseType;
	    }

	    // Method 1: hours × 100
	    int calculate(int hours) {
	        int calories = hours * 100;
	        return Math.min(calories, 1000);
	    }

	    // Method 2: cardio or strength
	    int calculate(int hours, String type) {
	        int calories;

	        if (type.equalsIgnoreCase("cardio")) {
	            calories = hours * 120;
	        } else if (type.equalsIgnoreCase("strength")) {
	            calories = hours * 80;
	        } else {
	            // default case for unknown type
	            calories = hours * 80;
	        }

	        return Math.min(calories, 1000);
	    }

	    // Method 3: hours × 100 + 50
	    int calculateWithBonus(int hours) {
	        int calories = (hours * 100) + 50;
	        return Math.min(calories, 1000);
	    }
	}

	 class Main {
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // Input reading
	        int hours1 = sc.nextInt();
	        int hours2 = sc.nextInt();
	        String type = sc.next();
	        int hours3 = sc.nextInt();
	        int id1 = sc.nextInt();
	        int id2 = sc.nextInt();
	        String type2 = sc.next();

	        Fitness f = new Fitness(0); // temporary object to use methods

	        // Method calls
	        int c1 = f.calculate(hours1);
	        int c2 = f.calculate(hours2, type);
	        int c3 = f.calculateWithBonus(hours3);

	        // Constructor calls
	        Fitness obj1 = new Fitness(id1);
	        Fitness obj2 = new Fitness(id2, type2);

	        // Output
	        System.out.println(c1);
	        System.out.println(c2);
	        System.out.println(c3);
	        System.out.println(obj1.memberId);
	        System.out.println(obj2.memberId);
	    }
	}


