package Week_1_Assessment_Task_5;

public class Main {

    public static void main(String[] args) {

        SubscriptionService service = new SubscriptionService();

        // Hardcoded Data
        String tier = "PRO";
        String[] addons = {"STORAGE", "AI-MODULE"};
        boolean yearly = true;
        int referrals = 4;

        service.calculateRevenue(tier, addons, yearly, referrals);
    }
}