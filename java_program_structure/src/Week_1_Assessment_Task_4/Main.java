package Week_1_Assessment_Task_4;

public class Main {

    public static void main(String[] args) {

        // Hardcoded Data
        Machine m1 = new Machine(201, "CNC");
        Machine m2 = new Machine(202, "Robotic Arm");

        // Display machine details
        m1.displayDetails();
        m2.displayDetails();

        // Print total machines
        System.out.println("Total Machines: " + Machine.getTotalMachines());
    }
}