class HospitalRunner{


	public static void main(String[] details){
		Hospital hospital = new Hospital();
		Department department = new Department();
		Docter docter = new Docter();
		
		hospital.department = department;
		hospital.hospitalName = "Astor";
		hospital.location = "Bangalore";
		hospital.noOfDoc = 156;
		
		department.docter = docter;
		department.deptId = "Gen-101";
		department.deptName = "Genral";
		department.location = "South-Wing";
		
		docter.docterId = 1001;
		docter.name = "Sanjana";
		docter.designation = "Intern";
		docter.speciality = "Gynac";
		
		hospital.getHospitalInfo();
	}
}