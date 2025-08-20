class Projector {
    static boolean isSwitchedOn;
    static int maxVolume = 10;
    static int minVolume = 0;
    static int currentVolume = 5;

    public static void onOrOff() {
        if (!isSwitchedOn) {
            isSwitchedOn = true;
            System.out.println("Projector is turned ON");
            System.out.println("Current Volume: " + currentVolume);
        } else {
            isSwitchedOn = false;
            System.out.println("Projector is turned OFF");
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
            System.out.println("Switch on the Projector to adjust volume");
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
            System.out.println("Switch on the Projector to adjust volume");
        }
    }
}
