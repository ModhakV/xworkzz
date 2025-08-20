class Shelf{

	int floorNo;
	String genre;
	int aisleNo;
	int shelfNo;
	Book book;
	
	public void getShelfInfo(){
		System.out.println("Shelf details loading....");
		System.out.println("Floor Number: " + floorNo);
		System.out.println("Genre: " + genre);
		System.out.println("Aisle Number: " + aisleNo);
		System.out.println("Shelf Number: " + shelfNo);
		
		this.book.getBookInfo();
	}
}