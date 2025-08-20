class Library{

	int libraryId;
	String name;
	String location;
	Shelf shelf;
	
	public void getLibraryInfo(){
		System.out.println("Loading Library details...");
		System.out.println("Library ID: " + libraryId);
		System.out.println("Name: " + name);
		System.out.println("Location: "+ location);
		
		this.shelf.getShelfInfo();
		
	}
	
	

}