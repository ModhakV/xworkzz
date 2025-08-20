class Tourism{
	static String touristPlaces[] = {"Eiffel Tower", "Great Wall of China", "Taj Mahal", "Statue of Liberty", "Colosseum", "Machu Picchu", "Grand Canyon", "Santorini", "Mount Fuji", "Niagara Falls", "Sydney Opera House", "Petra", "Big Ben", "Burj Khalifa", "Christ the Redeemer"};
	
	public static void main(String[] tour){
		
		System.out.println("Soome best tpurist spots are: ");
		for(String place: touristPlaces){
			System.out.println(place);
		}
	}
}