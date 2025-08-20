class Fan {
    static boolean isSwitchedOn;
    static int maxSpeed = 5;
    static int currentSpeed = 0;

    public static void onOrOff() {
        if (!isSwitchedOn) {
            isSwitchedOn = true;
            System.out.println("Fan is turned ON");
            System.out.println("Current Speed: " + currentSpeed);
        } else {
            isSwitchedOn = false;
            System.out.println("Fan is turned OFF");
        }
    }

    public static void increaseSpeed() {
        if (isSwitchedOn) {
            if (currentSpeed < maxSpeed) {
                currentSpeed = currentSpeed + 1;
                System.out.println("Speed increased to: " + currentSpeed);
            } else {
                System.out.println("Maximum speed reached");
            }
        } else {
            System.out.println("Switch on the Fan to adjust speed");
        }
    }

    public static void decreaseSpeed() {
        if (isSwitchedOn) {
            if (currentSpeed > 0) {
                currentSpeed = currentSpeed + 1;
                System.out.println("Speed decreased to: " + currentSpeed);
            } else {
                System.out.println("Speed is already at minimum");
            }
        } else {
            System.out.println("Switch on the Fan to adjust speed");
        }
    }
}
