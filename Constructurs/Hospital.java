class Hospital{

	String hospitalName;
	String location;
	int noOfDoc;
	
	Department department;
	
	public void getHospitalInfo(){
		System.out.println("Hospital Details are..");
		System.out.println("Hospital Name: " + hospitalName);
		System.out.println("Location: " + location);
		System.out.println("Number of docters available: " + noOfDoc);
		
		this.department.getDepartmentInfo();
	}
}