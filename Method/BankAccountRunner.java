class BankAccountRunner{
	
	static String bankName;
	static String ifscCode;
	
	public static void main(String[] args){
		System.out.println("Main started");
		
		
		double currentBalance = BankAccount.getBalance() ; 
		System.out.println("Current Balance is " + );
		
		// BankAccount.credit(2000.00);
		// System.out.println("Balance after crediting "+ BankAccount.balance);
		
		BankAccount.debit(500.00);
		System.out.println("The balance after debiting " + BankAccount.balance);
		
		boolean amountDebited = BankAccount.debit(100.00);
		System.out.println("The state of debited account is " + amountDebited);
		
		System.out.println("MAin Ended");
	}
}