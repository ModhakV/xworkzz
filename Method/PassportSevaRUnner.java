class PassportSevaRunner{
	
	public static void main(String seva[]){
		
		boolean userIsRegistered = PassportSeva.registerUser(null, null, null,null);
		System.out.println("User is registers: " + userIsRegistered);
		
		if(userIsRegistered)
			PassportSeva.getUserInfo();
	}

}