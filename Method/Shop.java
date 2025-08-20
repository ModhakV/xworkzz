class Shop{
	public static void sell(String vegetable, int quantity, int pricePerTenKgs){
		System.out.println("Shopkeeper buys from Agent");
		Agent.pruchase(vegetable, quantity, pricePerFiftyKgs);
		pricePerTenKgs = 1000;
		System.out.println("ShopKeeper bought " + vegetable + "for" + pricePerTenKgs + "per 10 Kgs");
		System.out.println("The shop keeper ends the deal with the agent");
	}
}