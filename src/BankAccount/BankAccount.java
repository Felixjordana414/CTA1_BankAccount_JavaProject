package bankaccount;


public class BankAccount{
	
	//Super class attributes
	protected String firstName;
	protected String lastName;
	protected int accountId;
	protected double balance;

	// Constructor
	public BankAccount() {
		balance = 0.00;
	}
	
	//Deposit method
	public void deposit(double depositAmt) {
		if(depositAmt <= 0) {
			throw new IllegalArgumentException(
				"Deposit must be greater than zero."	
			);
		}
		
		balance += depositAmt;
		
	}
	
	//Withdrawal method
	public void withdrawal(double withdrawalAmt) {
		if(withdrawalAmt <= 0) {
			throw new IllegalArgumentException(
				"The requested withdrawal amount must be greater than zero."
			);
		}
		
		if (balance < withdrawalAmt) {
			throw new IllegalArgumentException(
				"Insufficient funds."
			);
		}
		
		balance -= withdrawalAmt;
	}
	
	//First name setter/getter methods
	public void setFirstName(String enteredFirstName) {
		
		this.firstName = enteredFirstName;
	}
	
	public String getFirstName() {
		
		return firstName;
	}
	
	//Last name setter/getter methods
	public void setLastName(String enteredLastName) {
		
		this.lastName = enteredLastName;
	}
	
	
	public String getLastName() {
		
		return lastName;
	}
	
	//Account Id setter/getter methods
	public void setAccountId(int enteredAccountId) {
		
		this.accountId = enteredAccountId;
	}
	
	public int getAccountId() {
		
		return accountId;
	}
	
	// Balance getter method
	public double getBalance() {
		
		return balance;
	}

	//Currency formatter to account for negative balance readouts
	protected String formatCurrency(double amount) {
		if (amount < 0) {
			return String.format("-$%.2f", Math.abs(amount));
		}
		
		return String.format("$%.2f", amount);
	}
	
	//Account summary method
	public void accountSummary() {
		
		System.out.println("Account Summary");
		System.out.println("===============");
		
		System.out.printf("First Name: %s%n", getFirstName());
		System.out.printf("Last Name: %s%n", getLastName());
		System.out.printf("Account ID: %d%n", getAccountId());
		
		System.out.printf("Current Balance: $%.2f%n", getBalance());		
	}
	
	
}