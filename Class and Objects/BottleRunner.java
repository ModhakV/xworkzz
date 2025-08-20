class BottleRunner{

	public static void main(String[] args){
		Bottle bottleOne = new Bottle();
		bottleOne.companyName = "Butterfly";
		bottleOne.quantity = "750ml";
		bottleOne.material = "Steel";
		bottleOne.price = 800;
		bottleOne.isReusable = true;
		
		System.out.println("Company: " + bottleOne.companyName);
		System.out.println("Quantity: " + bottleOne.quantity);
		System.out.println("Material: " + bottleOne.material);
		System.out.println("Price: " + bottleOne.price);
		System.out.println("Reusable: " + bottleOne.isReusable);
	}
}