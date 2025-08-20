class Mixer{
	static boolean isSwitchedOn;
	static int maxSpeed = 4;
	static int initialSpeed;
	
	
	public static void main(String[] args){
		
		
	}
	
	public static void onOrOff(){
		if(isSwitchedOn == false){
			isSwitchedOn = true;
			System.out.println("The Mixer is turned on");
		}else if(isSwitchedOn == true){
			isSwitchedOn = false;
			System.out.println("Mixer is turned Off");
		}
	}
	
	public static void increaseSpeed(){
		
		if(isSwitchedOn == true){
			if(initialSpeed < maxSpeed){
				initialSpeed = initialSpeed + 1;
				System.out.println(initialSpeed);
			}else{
				System.out.println("Max Speed Attained");
			}
		}else{
			System.out.println("Switch On the Mixer");
		}
	}
	
	public static void decreaseSpeed(){
		if(isSwitchedOn == true){
			if(initialSpeed > 0){
				initialSpeed = initialSpeed - 1;
				System.out.println(initialSpeed);
			}else{
				System.out.println("The speed is at zero");
			}
		}else{
			System.out.println("Switch on the Mixer");
		}
	}
}