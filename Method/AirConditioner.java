class AirConditioner {
    static boolean isSwitchedOn;
    static int maxTemp = 30;
    static int minTemp = 16;
    static int currentTemp = 24;

    public static void onOrOff() {
        if (!isSwitchedOn) {
            isSwitchedOn = true;
            System.out.println("AC is turned ON");
            System.out.println("Current Temperature: " + currentTemp);
        } else {
            isSwitchedOn = false;
            System.out.println("AC is turned OFF");
        }
    }

    public static void increaseTemperature() {
        if (isSwitchedOn) {
            if (currentTemp < maxTemp) {
                currentTemp = currentTemp + 1;
                System.out.println("Temperature increased to: " + currentTemp);
            } else {
                System.out.println("Maximum temperature reached");
            }
        } else {
            System.out.println("Switch on the AC to adjust temperature");
        }
    }

    public static void decreaseTemperature() {
        if (isSwitchedOn) {
            if (currentTemp > minTemp) {
                currentTemp = currentTemp - 1;
                System.out.println("Temperature decreased to: " + currentTemp );
            } else {
                System.out.println("Minimum temperature reached");
            }
        } else {
            System.out.println("Switch on the AC to adjust temperature");
        }
    }
}
