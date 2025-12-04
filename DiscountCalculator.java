package com.codegnan.overloading;
import java.util.*;
public class DiscountCalculator {
	int amount;
    String type;

    // Constructor 1: only amount
    DiscountCalculator(int amount) {
        this.amount = amount;
    }

    // Constructor 2: amount + type
    DiscountCalculator(int amount, String type) {
        this.amount = amount;
        this.type = type;
    }

    // Method 1: discount on amount only (10%)
    int getDiscount(int amount) {
        int discount = (int)(amount * 0.10);
        return Math.min(discount, 100);  // cap at 100
    }

    // Method 2: discount based on type
    int getDiscount(int amount, String type) {
        int discount;
        if (type.equalsIgnoreCase("regular")) {
            discount = (int)(amount * 0.05);
        } else { // loyal
            discount = (int)(amount * 0.15);
        }
        return Math.min(discount, 100);
    }

    // Method 3: amount + bonus (10% + 5)
    int getDiscountWithBonus(int amount) {
        int discount = (int)(amount * 0.10) + 5;
        return Math.min(discount, 100);
    }
}

 class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Inputs as per problem
        int amount1 = sc.nextInt();
        int amount2 = sc.nextInt();
        String type = sc.next();
        int amount3 = sc.nextInt();
        int amount4 = sc.nextInt();
        int amount5 = sc.nextInt();
        String type2 = sc.next();

        DiscountCalculator dc = new DiscountCalculator(0); // temporary object

        // Method results
        int d1 = dc.getDiscount(amount1);
        int d2 = dc.getDiscount(amount2, type);
        int d3 = dc.getDiscountWithBonus(amount3);

        // Constructors
        DiscountCalculator c1 = new DiscountCalculator(amount4);
        DiscountCalculator c2 = new DiscountCalculator(amount5, type2);

        // Outputs
        System.out.println(d1);
        System.out.println(d2);
        System.out.println(d3);
        System.out.println(c1.amount);
        System.out.println(c2.amount);
    }
}
