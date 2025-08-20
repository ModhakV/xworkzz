class Department{

	String deptId;
	String deptName;
	String location;
	
	Docter docter;
	
	public void getDepartmentInfo(){
		System.out.println("Department details are..");
		System.out.println("Department ID: " + deptId);
		System.out.println("Department Name: " + deptName);
		System.out.println("Location: " + location);
		
		this.docter.getDocterInfo();
		
	}
	
}