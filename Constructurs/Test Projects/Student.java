class Student{

	String name;
	int rollNo;
	int[] marks;
	
	Student(String name, int rollNo, int[] marks){
		this.name = name;
		this.rollNo = rollNo;
		this.marks = marks;
	}
	
	public double calculateAvg(){
		int total = 0;
		
		for(int mark: marks){
			total += mark;
		}
		
		double avg = total / (double)marks.length;
		
		return avg;
	}
	
	public char calculateGrade(){
		double avg = calculateAvg();
		
		if(avg >= 90) return 'A';
		else if(avg >= 75) return 'B';
		else if(avg >= 60) return 'C';
		else if(avg >=40) return 'D';
		else return 'F';
	}
	
	public void displayDetails(){
		System.out.println("Name: " + name);
		System.out.println("Roll Number: " + rollNo);
		System.out.println("Marks: ");
		
		for(int mark: marks){
			System.out.println(mark);
		}
		System.out.println("Average: " + calculateAvg());
		System.out.println("Grade: " + calculateGrade());
	}
}