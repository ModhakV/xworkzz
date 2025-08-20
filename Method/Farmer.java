class Farmer{
	public static void farm(String vegetable, int quantity){
		System.out.println("Farmer has harvested the crop");
		vegetable = "Potatoes";
		System.out.println("Farmer harvested " + quantity + " Kgs of " + vegetable);
		System.out.println("Farmer packs and sends to broker");
	}
}