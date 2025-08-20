class Swiggy{

	static String foodName;
	static int quantity;
	static int foodPrice;
	
	
	public static int getFoodPrice(String foodName){
		
		foodPrice = 0;
		
		if(foodName == "Idli"){
			foodPrice = 40;
			return foodPrice;
		}else if(foodName == "Pizza"){
			foodPrice = 120;
			return foodPrice;
		}else if(foodName == "Pasta"){
			foodPrice = 80 ;
			return foodPrice;
		}else if(foodName == "French Fries"){
			foodPrice = 111;
			return foodPrice;
		}else if(foodName == "Burger"){
			foodPrice = 150;
			return foodPrice;
		}else if(foodName == "Cheese Fries"){
			foodPrice = 119;
			return foodPrice;
		}else if(foodName == "Sandwich"){
			foodPrice = 115;
			return foodPrice;
		}else if(foodName == "Shawarma"){
			foodPrice = 90;
			return foodPrice;
		}else {
			System.out.println("Food Name is Invalid");
		}
	return foodPrice;
	}

}