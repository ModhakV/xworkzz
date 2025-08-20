class Zomato{
	
	static String foodName;
	static int foodPrice;
	static int quantity;
	
	
	public static int getFoodPrice(String foodName){
		
		foodPrice = 0;
		
		if(foodName == "Cheese chilli fries"){
			foodPrice = 80;
			return foodPrice;
		}else if(foodName == "Sandwich"){
			foodPrice = 40;
			return foodPrice;
		}else if(foodName == "Burger"){
			foodPrice = 120;
			return foodPrice;
		}else if(foodName == "Wings"){
			foodPrice = 150;
			return foodPrice;
		}else if(foodName == "Chicken Popcorn"){
			foodPrice = 135;
			return foodPrice;
		}else if(foodName == "Chicken Strips"){
			foodPrice = 146;
			return foodPrice;
		}else System.out.println("Food item not available");
		
		
	return foodPrice;
	}
	

}