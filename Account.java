package oops;

public class Account {

	private int accountNumber;
	private double bal;
	
	public Account() {
		this.accountNumber=0;
		this.bal=0.0;
	}
	
	public Account(int accountNumber, double initialbal) {
		this.accountNumber=accountNumber;
		this.bal=initialbal;
		
	}
	
	public void deposit(double amount) {
		if (amount>0) {
			bal +=amount;
			System.out.println("Amount successfully deposited is:"+amount);
		}
		
		else {
			
			System.out.println("Invalid amount deposited is:");
		}
	}
	
	
	public void withdraw(double amount) {
		
		if(amount >0 && amount <=bal) {
			bal -= amount;
			System.out.println("Amount successfully withdrawn is: "+amount);
		}
		
		else if(amount>bal) {
			System.out.println("Insufficient balance");
		}
		else {
			System.out.println("Invalid withdrawal amount");
		}
		
	}
	
	public double checkBalance() {
		return bal;
		
	}
	
	public int getAccountNumber() {
		return accountNumber;
		
	}
	
	public static void main(String[] args) {

		Account defaultAccount =new Account();
		System.out.println("Default Account:");
		System.out.println("Account Number: "+defaultAccount.getAccountNumber());
		System.out.println("Initial Balance: "+ defaultAccount.checkBalance());
		
		System.out.println();
		
		Account paramAccount =new Account();
		System.out.println("Account:");
		System.out.println("Account Number: "+paramAccount.getAccountNumber());
		System.out.println("Initial Balance: "+ paramAccount.checkBalance());
		
		paramAccount.deposit(1000.00);
		System.out.println("Balance after deposit: "+ paramAccount.checkBalance());
		
		paramAccount.withdraw(200.00);
		System.out.println("Balance after Withdrawal:" + paramAccount.checkBalance());
		
		paramAccount.withdraw(2000.00);
		
	
		
	}

}
