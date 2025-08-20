class HotelMenu{
	static String menuItems[] = { "Chicken Biryani", "Paneer Butter Masala", "Masala Dosa", "Veg Pulao", "Mutton Curry", "Butter Naan", "Tandoori Chicken", "Gobi Manchurian", "Fish Fry", "Egg Curry", "Dal Tadka", "Chole Bhature", "Chicken 65", "Idli Sambar", "Prawn Masala", "Malai Kofta", "Aloo Paratha", "Veg Fried Rice", "Lemon Rice", "Schezwan Noodles", "Kadai Paneer", "Mushroom Curry", "Jeera Rice", "Curd Rice", "Chicken Shawarma" };
	
	public static void getMenuItems(){
		
		for(String item: menuItems){
			System.out.println(item);
	  }
	}

}