class Customer{
	
	public static void buy(String vegetable, int quantity, int pricePerOneKg){
		System.out.println("Customer starts buying");
		Shop.sell(vegetable, quantity, pricePerTenKgs);
		quantity = 1;
		pricePerOneKg = 115;
		System.out.println("Customer bought" + quantity + "of" + vegetable + "for " + pricePerOneKg);
		System.out.println("Customer buying ends");
	}
}