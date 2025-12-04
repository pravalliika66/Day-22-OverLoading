package com.codegnan.overloading;
import java.util.*;
public class Employee {
	
	    int id;
	    String role;

	    // Overloaded Constructor 1: only ID
	    Employee(int id) {
	        this.id = id;
	        this.role = "";
	    }

	    // Overloaded Constructor 2: ID + role
	    Employee(int id, String role) {
	        this.id = id;
	        this.role = role;
	    }

	    // Method 1: hours × 20
	    int computePay(int hours) {
	        return cap(hours * 20);
	    }

	    // Method 2: based on role and hours
	    int computePay(int hours, String role) {

	        // default invalid roles to manager
	        if (!role.equalsIgnoreCase("staff") && !role.equalsIgnoreCase("manager")) {
	            role = "manager";
	        }

	        int pay = 0;
	        if (role.equalsIgnoreCase("staff")) {
	            pay = hours * 15;
	        } else { // manager
	            pay = hours * 25;
	        }

	        return cap(pay);
	    }

	    // Method 3: hours × 20 + 30
	    int computePay(double hours) {
	        int pay = (int)(hours * 20 + 30);
	        return cap(pay);
	    }

	    // cap at 1000
	    int cap(int amount) {
	        if (amount > 1000) return 1000;
	        return amount;
	    }
	}

	 class Main {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int hours1 = sc.nextInt();  // method 1

	        int hours2 = sc.nextInt();   // method 2
	        String role2 = sc.next();    // role for method 2

	        int hours3 = sc.nextInt();  // method 3

	        int id1 = sc.nextInt();     // constructor 1

	        int id2 = sc.nextInt();     // constructor 2
	        String roleConst = sc.next(); // role for constructor 2

	        Employee e1 = new Employee(id1);
	        Employee e2 = new Employee(id2, roleConst);

	        // Call overloaded methods
	        System.out.println(e1.computePay(hours1));
	        System.out.println(e1.computePay(hours2, role2));
	        System.out.println(e1.computePay((double)hours3));

	        // Output IDs from constructors
	        System.out.println(e1.id);
	        System.out.println(e2.id);
	    }
	}

}
