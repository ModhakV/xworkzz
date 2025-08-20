class Agent{
	public static void purchase(String vegetable, int quantity, int pricePerFiftyKgs){
		System.out.println("Agent starts purchasing from Broker");
		Broker.brokerage(vegetable, quantity, pricePerHundredKg);
		pricePerFiftyKgs = 4000;
		System.out.println("Agent buys " + vegetable + "for " + pricePerFiftyKgs + " per 50kgs");
		System.out.println("Agent ends the deal");
	}
}