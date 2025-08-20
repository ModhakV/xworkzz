class Prime{
	
	
	static String prime1 = "War Dogs";
	static String prime2 = "One Piece";
	static String prime3 = "Tenet";
	static String prime4 = "Inception";
	static String prime5 = "Interstellar";
	
	static String primeMovies[] = {prime1, prime2, prime3, prime4, prime5};
	
	public static void main(String[] args){
		
		System.out.println("These are the top five movies or series on PrimeVideos right now: ");
		
		for(String prime: primeMovies){
			System.out.println(prime);
		}
	}

}