class LibraryRunner{

	public static void main(String[] library){
		Shelf shelf = new Shelf();
		
		Library lib = new Library();
		lib.libraryId = 101;
		lib.name = "Mahatma Ghandi Library";
		lib.location = "Banashankri";
		
		lib.shelf = shelf;
		shelf.floorNo = 2;
		shelf.genre = "Horror";
		shelf.aisleNo = 4;
		shelf.shelfNo = 3;
		
		
		
		Book book = new Book();
		book.bookId = 1001;
		book.bookName = "Chucky";
		book.author = "Don Mancini";
		book.publisher = "The Story tellera";
		
		shelf.book = book;
		
		lib.getLibraryInfo();
	}
}