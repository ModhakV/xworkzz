class CustomerRunner{
	public static void main(String[] args){
		System.out.println("Main started");
		Farmer.farm(Potatoes, 1000);
		Broker.brokerage(Potatoes, 1000, 5000);
		Agent.purchase(Potatoes, 1000, 4000);
		Shop.sell(Potatoes, 50, 1000);
		Customer.buy(Potatoes, 1, 115);
		System.out.println("Main Ended");
		
	}
}