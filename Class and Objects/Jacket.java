class Jacket{

	int jacketId;
	String brand;
	String size;
	double price;
	String materialType;
	String color;
	
	// Jacket(){
		
	// }
	
	Jacket(int jacketId, String brand, String size, double price, String materialType, String color){
		this.jacketId = jacketId;
		this.brand = brand;
		this.size = size;
		this.price = price;
		this.materialType = materialType;
		this.color = color;
	}
	
	public void getJacketDetails(){
		System.out.println("Jacket - ID: " + jacketId);
		System.out.println("Brand: " + brand);
		System.out.println("Size: " + size);
		System.out.println("Price: " + price);
		System.out.println("Material Type: " + materialType);
		System.out.println("Color: " + color);
	}
}