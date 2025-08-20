class Account{
	
	Account(String yourName, long mobileNo, int userId, String email, String password, String confirmPassword){
		System.out.println("Constructor is being invoked");
		this.yourName = yourName;
		this.mobileNo = mobileNo;
		this.userId = userId;
		this.email = email;
		this.password = password;
		this.confirmPassword = confirmPassword;
	}

	String yourName;
	long mobileNo;
	int userId;
	String email;
	String password;
	String confirmPassword;


	public void getAccountInfo(){
		if(password == confirmPassword){
			System.out.println("Name: " + yourName);
			System.out.println("Mobile: " + mobileNo);
			System.out.println("User-ID: " + userId);
			System.out.println("Email: " + email);
		}else System.out.println("Passwords doesnt match!");
	}
}