class Speaker{
	static boolean isConnected;
	static int maxVolume = 8;
	static int currentVolume = 3;
	
	public static void onOrOff(){
		if(isConnected == false){
			isConnected = true;
			System.out.println("The speaker is turned on");
		}else if(isConnected == true){
			isConnected = false;
			System.out.println("The speaker is turned on");
		}
	}
	public static void volumeIncrease(){
		if(isConnected == true){
			if(currentVolume <= maxVolume){
				currentVolume = currentVolume + 1;
				System.out.println("The volume is " + currentVolume);
				
			}else{
				System.out.println("Max Volume reached " + maxVolume);
			}
		}else{
			System.out.println("Turn on the Speaker");
		}
	}
	
	public static void volumeDecrease(){
		if(isConnected == true){
			if(currentVolume > 0){
				currentVolume = currentVolume - 1;
				System.out.println("The current volume is " + currentVolume);
			}else{
				System.out.println("It is on Mute");
			}
		}else{
			System.out.println("Turn on Speaker");
		}
	}
}