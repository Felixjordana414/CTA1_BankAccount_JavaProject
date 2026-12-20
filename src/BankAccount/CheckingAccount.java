package bankaccount;

public class CheckingAccount extends BankAccount {
	
	// Checking account attributes
	private double interestRate = 0.00;
	private final double overdraftFee = 30.00;
	
	//Interest rate setter/getter methods
	public void setInterestRate(double enteredInterestRate) {
		
		interestRate = (enteredInterestRate / 100.00);
	}
	
	public double getInterestRate() {
		
		return (interestRate * 100);
	}
	
	//Process withdrawal for Checking account
	public void processWithdrawal(double withdrawalAmt) {
		
		if(withdrawalAmt <= 0) {
			System.out.println("Invalid withdrawal amount, please enter a number greater than 0.");
			return;
		}
		
		if (balance >= withdrawalAmt) {
			super.withdrawal(withdrawalAmt);
			
			System.out.println("Your requested withdrawal amount posted successfully.");
		}
		else {
			
			balance -= (withdrawalAmt + overdraftFee);
			
			System.out.println("We covered your withdrawal request, however your account is now overdrafted.");
			System.out.printf("An overdraft fee of $%.2f has been assessed.%n", overdraftFee);
		}
		
		System.out.printf("Current Balance: $%sf%n", formatCurrency(getBalance()));
	}
	
	// Display checking account
	public void displayAccount() {
		
		accountSummary();
		
		System.out.printf("Interest Rate: %.2f%%%n", getInterestRate());
	}
}
