class PassportSeva{

	static String givenName;
	static String surName;
	static String password;
	static String confirmPassword;
	
	public static boolean registerUser(String gName, String sName, String pwd, String cPwd){
		
		boolean isUserRegistered = false;
		boolean isGivenNameValid = false;
		boolean isSurNameValid = false;
		boolean isPwdValid = false;
		boolean isConfirmPwdValid = false;
		
		
		if(gName != null){
			givenName = gName;
			isGivenNameValid = true;
		}else{
			System.out.println("GivenName is not valid");
		}
		
		if(sName != null){
			surName = sName;
			isSurNameValid = true;
		}else{
			System.out.println("LastName is not valid");
		}
		
		if(pwd != null){
			password = pwd;
			isPwdValid = true;
		}else System.out.println("Password not valid");
		
		if(cPwd != null && cPwd == pwd){
			confirmPassword = cPwd;
			isConfirmPwdValid = true;
		}else System.out.println("Confirm password is not valid");
		
		if(isGivenNameValid == true && isSurNameValid == true && isPwdValid == true && isConfirmPwdValid == true){
			isUserRegistered = true;
		}else System.out.println("User is not valid");
	return isUserRegistered;
	}
	
	
	public static void getUserInfo(){
		
		System.out.println("First Name is: " + givenName);
		System.out.println("Sur Name is: " + surName);
		System.out.println("Password is: " + password);
		System.out.println("Confirmed password is: " + confirmPassword);
	}
}