package com.codegnan.overloading;
public class BankAccount {
	
	    double balance;

	    // Parameterized constructor
	    BankAccount(double openingBalance) {
	        balance = openingBalance;
	    }

	    // Deposit by cash
	    void deposit(double amount) {
	        balance += amount;
	        System.out.println("Cash deposit: ₹" + amount);
	    }

	    // Deposit by cheque
	    void deposit(double amount, int chequeNumber) {
	        balance += amount;
	        System.out.println("Cheque deposit: ₹" + amount + " | Cheque No: " + chequeNumber);
	    }

	    // Deposit by online transfer
	    void deposit(double amount, String transactionId, String bankName) {
	        balance += amount;
	        System.out.println("Online Transfer: ₹" + amount + " | Transaction ID: " + transactionId + " | Bank: " + bankName);
	    }

	    // Show current balance
	    void showBalance() {
	        System.out.println("Current Balance: ₹" + balance);
	    }
	}

	class Main {
	    public static void main(String[] args) {

	        // Create account with opening balance ₹5000
	        BankAccount acc = new BankAccount(5000);

	        // Call deposit methods
	        acc.deposit(1000);                          // Cash deposit
	        acc.deposit(2000, 123456);                  // Cheque deposit
	        acc.deposit(1500, "TXN98765", "HDFC Bank"); // Online transfer

	        // Display final balance
	        acc.showBalance();
	    }
	}

