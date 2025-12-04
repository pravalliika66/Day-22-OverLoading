package com.codegnan.overloading;
import java.util.*;

public class DonationMatch {

	    int donorId;
	    String donorType;

	    // Constructor 1: only donor ID
	    DonationMatch(int donorId) {
	        this.donorId = donorId;
	    }

	    // Constructor 2: donor ID + donor type
	    DonationMatch(int donorId, String donorType) {
	        this.donorId = donorId;
	        this.donorType = donorType;
	    }

	    // Method 1: donation × 2
	    int match(int donation) {
	        int result = donation * 2;
	        return Math.min(result, 10000);
	    }

	    // Method 2: match based on donor type
	    int match(int donation, String type) {
	        int result;

	        if (type.equalsIgnoreCase("individual")) {
	            result = donation * 3;
	        } else if (type.equalsIgnoreCase("corporate")) {
	            result = donation * 4;
	        } else {
	            // default = corporate match for invalid types
	            result = donation * 4;
	        }

	        return Math.min(result, 10000);
	    }

	    // Method 3: donation × 2 + 100
	    int matchWithBonus(int donation) {
	        int result = (donation * 2) + 100;
	        return Math.min(result, 10000);
	    }
	}

	class Main {
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // Reading inputs
	        int d1 = sc.nextInt();
	        int d2 = sc.nextInt();
	        String type1 = sc.next();
	        int d3 = sc.nextInt();
	        int id1 = sc.nextInt();
	        int id2 = sc.nextInt();
	        String type2 = sc.next();

	        DonationMatch dm = new DonationMatch(0); // temporary object

	        // Method calculations
	        int m1 = dm.match(d1);
	        int m2 = dm.match(d2, type1);
	        int m3 = dm.matchWithBonus(d3);

	        // Constructors
	        DonationMatch c1 = new DonationMatch(id1);
	        DonationMatch c2 = new DonationMatch(id2, type2);

	        // Output
	        System.out.println(m1);
	        System.out.println(m2);
	        System.out.println(m3);
	        System.out.println(c1.donorId);
	        System.out.println(c2.donorId);
	    }
	}


