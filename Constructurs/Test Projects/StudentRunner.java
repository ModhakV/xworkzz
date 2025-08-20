class StudentRunner{

	public static void main(String[] args){
		
		
		Student s1 = new Student("Modhak", 1001, new int[]{85, 67, 90, 96, 56});
        Student s2 = new Student("Bob", 102, new int[]{65, 70, 68, 72, 75});
        Student s3 = new Student("Charlie", 103, new int[]{45, 55, 50, 60, 58});
        Student s4 = new Student("David", 104, new int[]{30, 35, 40, 28, 25});
		
		Student[] students = {s1, s2, s3, s4};
		
		System.out.println("Student details are.....");
		for(Student s: students){
			s.displayDetails();
		}
	}
}