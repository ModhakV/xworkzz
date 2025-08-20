class Book{

	int bookId;
	String bookName;
	String author;
	String publisher;
	
	
	public void getBookInfo(){
		System.out.println("Books details Loading...");
		System.out.println("Book ID: " + bookId);
		System.out.println("Book Name: " + bookName);
		System.out.println("Author: " + author);
		System.out.println("Publisher: " + publisher);	
	}

}