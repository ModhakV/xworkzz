class Juices{

	static String juicesMenu[] = {"Orange", "Apple", "Mango", "Pineapple", "Grape", "Watermelon", "Pomegranate", "Lemon", "Guava", "Carrot", "Beetroot", "Tomato", "Cranberry", "Papaya", "Lychee"};
	
	public static void main(String[] args){
		
		System.out.println("Juices available are:");
		
		for(String juice: juicesMenu){
			System.out.println(juice);
		}
	}
}