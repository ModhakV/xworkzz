class SuperMarket{
	static String iceCreams[] = { "  Amul", "Kwality Walls", "Arun", "Mother Dairy", "Havmor", "Vadilal", "Creambell", "Baskin Robbins", "Naturals", "Ibaco" };
	static String perfumes[] = { "Dior", "Bellavita", "Axe", "Chanel", "Gucci", "Fogg", "Park Avenue", "Denver", "Skinn", "Engage" };
	static String groceries[] = {"Rice", "Wheat Flour", "Sugar", "Salt", "  Tur Dal", "Cooking Oil", "Tea Powder", "Coffee", "Chilli Powder", "Toor Dal" };
	
	public static void main(String[] args){
		
		System.out.println("The Super-Market has following icecreams :");

		for(String iceCream: iceCreams){
			System.out.println(iceCream);
		}
		
		System.out.println("The Super-Market has following perfumes :");
		
		for(String perfume : perfumes){
			System.out.println(perfume);
		}
		
		System.out.println("The Super-Market has following groceries :");
		
		for(String grocery : groceries){
			System.out.println(grocery);
		}
	}

}