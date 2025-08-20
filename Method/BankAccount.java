class BankAccount{
	static double balance = 2000.00;

	                  s  double getBalance(){
							 return balance;
						 }
						 
	
	   
	public static boolean credit(double amount){
		System.out.println("Credit Method started");
		 boolean isAmountCredited = false;
		if(amount > 0.00){
			balance = balance + amount;
			isAmountCredited = true;
		}else{
			System.out.println("Not enough funds" + balance);
		}
		System.out.println("Credit Mehtod ended");
	return isAmountCredited;
	}
	
	public static double debit(double amount){
		System.out.println("Debit started");
		
		if(amount <= balance){
			balance = balance - amount;
		}else{
			System.out.println("Inssuficient balance");
		}
		System.out.println("Debit Mehtod ended");
	return balance;
		
	}

}