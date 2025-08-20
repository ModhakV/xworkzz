class AccountRunner{

	public static void main(String[] args){
		
		Account user5 = new Account("Pranav", 9900123456l,105,  "pranav@gmail.com", "pranav@gmail", "pranav@gmail");
		user5.getAccountInfo();
		System.out.println();
		
		Account user1 = new Account("John Doe", 8997998050l, 101, "johndoe@gmail.com", "qwert123@234", "qwert123@234");
		user1.getAccountInfo();
		
		System.out.println();
		
		Account user2 = new Account("Jenn Doe", 8997898050l, 102, "jenndoe@gmail.com", "qport123@234", "qport123@234");
		user2.getAccountInfo();
		
		
		System.out.println();
		
		Account user3 = new Account("Jaggi", 1345267889l, 103, "jaggi@gmil.com", "port@1234", "port@1234");
		user3.getAccountInfo();
		System.out.println();
		
		
		Account user4 = new Account("Raju", 9988780900l, 104, "raju@gmail.com", "raju@123", "raju@123");
		user4.getAccountInfo();
		System.out.println();
		
		
		
		
		// Account user2 = new Account();
		// user2.yourName = "Jenny Doe";
		// user2.mobileNo = 8996798050l;
		// user2.userId = 102;
		// user2.email = "jennydoe@gmail.com";
		// user2.password = "poert123@234";
		// user2.confirmPassword = "port123@234";
		
		// user2.getAccountInfo();
	}

}