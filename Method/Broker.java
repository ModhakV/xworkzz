class Broker{
	public static void brokerage(String vegetable, int quantity, int pricePerHundredKg){
		System.out.println("Broker starts negotiating with farmer regarding the price");
		pricePerHundredKg = 5000;
		Farmer.farm(vegetable, quantity);
		System.out.println("Broker bought " + vegetable + " for " + pricePerHundredKg + " per 100 kgs");
		System.out.println("Broker ends the deal");
	}
}