package bankaccount;

import java.util.Scanner;

public class BankAccountTest {
	
	public static void main(String[] args) {
		
		Scanner scnr = new Scanner(System.in);
		
		CheckingAccount checking = new CheckingAccount();
		
		
        // Collect account information
        System.out.println("Welcome to the Bank Account System!");

        System.out.print("Please enter the account holder's First Name: ");
        checking.setFirstName(scnr.nextLine());

        System.out.print("Next, enter their Last Name: ");
        checking.setLastName(scnr.nextLine());

        System.out.print("Please enter the new Account ID: ");
        checking.setAccountId(scnr.nextInt());

        double initialBalance;
        while (true) {
        	System.out.print("And what will be their starting balance?: $");
        	initialBalance = scnr.nextDouble();
        	
        	try {
        		checking.deposit(initialBalance);
        		break;
        	} catch (IllegalArgumentException e) {
        		System.out.println("Unable to create the account with a negative balance: " + e.getMessage());
        		System.out.println("Please enter a starting balance greater than $0.00.");
        	}
        }


        System.out.print("Finally, enter their Interest Rate (%): ");
        double intRate = scnr.nextDouble();

        checking.setInterestRate(intRate);

        // Display account information
        System.out.println("\nInitial Account Information");
        checking.displayAccount();

        // Standard withdrawal test
        System.out.print("\nEnter withdrawal amount: $");
        double withdrawalAmt = scnr.nextDouble();

        checking.processWithdrawal(withdrawalAmt);

        // Overdraft test
        System.out.print("\nEnter another withdrawal amount: $");
        withdrawalAmt = scnr.nextDouble();

        checking.processWithdrawal(withdrawalAmt);

        // Final account summary
        System.out.println("\nFinal Account Information");
        checking.displayAccount();

        scnr.close();
	}
}
