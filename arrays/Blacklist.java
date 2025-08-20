class Blacklist{
	
	static String cast1 = "Raymond Reddington";
	static String cast2 = "Masha Rastova";
	static String cast3 = "Donald Ressler";
	static String cast4 = "Aram";
	static String cast5 = "Harold Cooper";
	static String cast6 = "Dembe";
	static String cast7 = "Tom Keen";
	static String cast8 = "Samar";
	static String cast9 = "Katarina Rastova";
	static String cast10 = "Rudiger";
	
	static String BlacklistChar[] = {cast1, cast2, cast3, cast4, cast5, cast6, cast7, cast8, cast9, cast10};
	
	public static void main(String[] charecters){
		System.out.println("The cast of the series Blacklist is:");
		
		for(String playedBy : BlacklistChar){
			System.out.println(playedBy);
		}
	}
}