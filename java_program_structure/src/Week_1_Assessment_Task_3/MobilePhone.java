package Week_1_Assessment_Task_3;

public class MobilePhone {

    // Private data member
    private int batteryLevel;

    // Constructor
    public MobilePhone(int initialBattery) {
        this.batteryLevel = initialBattery;
    }

    // Public method to charge battery
    public void chargeBattery(int amount) {
        batteryLevel += amount;

        if (batteryLevel > 100) {
            batteryLevel = 100; // Maximum battery limit
        }
    }

    // Public method to use battery
    public void useBattery(int amount) {
        batteryLevel -= amount;

        if (batteryLevel < 0) {
            batteryLevel = 0; // Minimum battery limit
        }
    }

    // Public method to display battery level
    public void displayBatteryLevel() {
        System.out.println("Battery Level: " + batteryLevel + "%");
    }
}
