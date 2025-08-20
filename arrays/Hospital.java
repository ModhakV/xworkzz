class Hospital{
	

	public static void patientDetails(String patientName, int age, String email, long phoneNo, String disease){
		
		System.out.println("Patient Details");
		
		Docter.details(patientName, age, disease);
		
		System.out.println("Treatment ended");
	}
}