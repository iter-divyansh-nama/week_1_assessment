package Week_1_Assessment_Task_3;

public class Main {

    public static void main(String[] args) {

        // Hardcoded Data
        MobilePhone phone = new MobilePhone(50); // Initial Battery = 50

        phone.chargeBattery(30);  // Charge Amount = 30
        phone.useBattery(20);     // Usage Amount = 20

        phone.displayBatteryLevel(); // Expected Output
    }
}