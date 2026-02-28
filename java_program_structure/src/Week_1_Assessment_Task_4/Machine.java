package Week_1_Assessment_Task_4;

public class Machine {

    // Static variable to count total machines
    private static int totalMachines = 0;

    // Non-static data members
    private int machineId;
    private String machineType;

    // Static Initializer Block
    static {
        System.out.println("Factory Monitoring System Started");
    }

    // Instance Initializer Block
    {
        System.out.println("Machine Object Created");
    }

    // Constructor
    public Machine(int machineId, String machineType) {
        this.machineId = machineId;
        this.machineType = machineType;
        totalMachines++;
    }

    // Non-static method to display machine details
    public void displayDetails() {
        System.out.println(machineId + " " + machineType);
    }

    // Static method to get total machine count
    public static int getTotalMachines() {
        return totalMachines;
    }
}