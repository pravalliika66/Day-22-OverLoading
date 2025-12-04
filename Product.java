package com.codegnan.overloading;

public class Product {
	int productId;
    String productName;
    double price;
    int quantity;

    // Constructor 1: Accepts all fields
    Product(int productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    // Constructor 2: Accepts only ID and Name
    Product(int productId, String productName) {
        this.productId = productId;
        this.productName = productName;
        this.price = 0.0;
        this.quantity = 1;
    }

    // Overloaded method 1: Set quantity
    void updateQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Overloaded method 2: Add or replace quantity
    void updateQuantity(int quantity, boolean add) {
        if (add) {
            this.quantity += quantity;
        } else {
            this.quantity = quantity;
        }
    }

    // Add stock
    void addStock(int qty) {
        quantity += qty;
        System.out.println(qty + " units added to stock.");
    }

    // Remove stock only if available
    void removeStock(int qty) {
        if (qty <= quantity) {
            quantity -= qty;
            System.out.println(qty + " units removed from stock.");
        } else {
            System.out.println("Not enough stock to remove!");
        }
    }

    // Discount % based on quantity
    double getDiscountPercent() {
        if (quantity >= 6)
            return 15;
        else if (quantity >= 3)
            return 10;
        else
            return 5;
    }

    // Total cost before discount
    double getTotalCost() {
        return price * quantity;
    }

    // Discount amount
    double getDiscountAmount() {
        return (getDiscountPercent() / 100) * getTotalCost();
    }

    // Final payable amount
    double getFinalPrice() {
        return getTotalCost() - getDiscountAmount();
    }

    // Display all details
    void printProductDetails() {
        System.out.println("----- PRODUCT DETAILS -----");
        System.out.println("Product ID      : " + productId);
        System.out.println("Product Name    : " + productName);
        System.out.println("Price per Unit  : ₹" + price);
        System.out.println("Quantity        : " + quantity);

        System.out.println("Discount %      : " + getDiscountPercent() + "%");
        System.out.println("Discount Amount : ₹" + getDiscountAmount());
        System.out.println("Final Amount    : ₹" + getFinalPrice());
        System.out.println("----------------------------");
    }
}


 class Main {
    public static void main(String[] args) {

        // Create product using full constructor
        Product p1 = new Product(101, "Wireless Keyboard", 1500, 4);

        // Inventory actions
        p1.addStock(2);     // Now quantity = 6 → 15% discount
        p1.removeStock(1);  // Now quantity = 5 → 10% discount

        // Update quantity examples
        p1.updateQuantity(3, true);  // Add 3 → quantity = 8
        p1.updateQuantity(5);        // Set quantity to 5 → 10% discount

        // Print final details
        p1.printProductDetails();
    }
}
