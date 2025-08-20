class Tv {
    static boolean isSwitchedOn;
    static int maxVolume = 100;
    static int minVolume = 0;
    static int currentVolume = 20;

    public static void onOrOff() {
        if (!isSwitchedOn) {
            isSwitchedOn = true;
            System.out.println("TV is turned ON");
            System.out.println("Current Volume: " + currentVolume);
        } else {
            isSwitchedOn = false;
            System.out.println("TV is turned OFF");
        }
    }

    public static void increaseVolume() {
        if (isSwitchedOn) {
            if (currentVolume < maxVolume) {
                currentVolume = currentVolume + 1;
                System.out.println("Volume increased to: " + currentVolume);
            } else {
                System.out.println("Maximum volume reached");
            }
        } else {
            System.out.println("Switch on the TV to adjust volume");
        }
    }

    public static void decreaseVolume() {
        if (isSwitchedOn) {
            if (currentVolume > minVolume) {
                currentVolume = currentVolume - 1;
                System.out.println("Volume decreased to: " + currentVolume);
            } else {
                System.out.println("Volume is already at minimum");
            }
        } else {
            System.out.println("Switch on the TV to adjust volume");
        }
    }
}
