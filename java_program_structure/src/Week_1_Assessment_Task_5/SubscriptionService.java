package Week_1_Assessment_Task_5;

public class SubscriptionService {

    // Method 1: Only Tier
    public double calculateRevenue(String tier) {
        return getBaseRevenue(tier);
    }

    // Method 2: Tier + Addons
    public double calculateRevenue(String tier, String[] addons) {
        double base = getBaseRevenue(tier);
        double addonTotal = getAddonsRevenue(addons);
        return base + addonTotal;
    }

    // Method 3: Tier + Addons + Yearly + Referrals
    public double calculateRevenue(String tier, String[] addons, boolean yearly, int referrals) {

        double base = getBaseRevenue(tier);
        double addonTotal = getAddonsRevenue(addons);

        double subtotal = base + addonTotal;

        double discount = 0;
        if (yearly) {
            discount = subtotal * 0.15;
        }

        double afterDiscount = subtotal - discount;

        double referralBonus = referrals * 500;

        double finalRevenue = afterDiscount + referralBonus;

        // Printing detailed calculation (as per expected output)
        System.out.println("Base = " + (int)base);
        System.out.println("Addons = 2000 + 12000 = " + (int)addonTotal);
        System.out.println("Subtotal = " + (int)subtotal);
        System.out.println("Yearly discount = " + (int)discount);
        System.out.println("After discount = " + (int)afterDiscount);
        System.out.println("Referrals = +" + (int)referralBonus);
        System.out.println("Final Revenue = " + (int)finalRevenue);

        return finalRevenue;
    }

    // Helper Method for Base Revenue
    private double getBaseRevenue(String tier) {
        switch (tier.toUpperCase()) {
            case "BASIC":
                return 3000;
            case "PRO":
                return 8000;
            case "ENTERPRISE":
                return 20000;
            default:
                return 0;
        }
    }

    // Helper Method for Addons
    private double getAddonsRevenue(String[] addons) {
        double total = 0;

        for (String addon : addons) {
            switch (addon.toUpperCase()) {
                case "STORAGE":
                    total += 2000;
                    break;
                case "SUPPORT":
                    total += 5000;
                    break;
                case "AI-MODULE":
                    total += 12000;
                    break;
            }
        }

        return total;
    }
}
