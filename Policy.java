public class Policy {
    private int policyId;
    private String policyType;
    private double premium;
    private boolean isActive;
    private int customerId;

    public Policy(int policyId, String policyType, int customerId, int customerAge) {
        this.policyId = policyId;
        this.policyType = policyType;
        this.customerId = customerId;
        this.isActive = true;
        this.premium = calculatePremium(policyType, customerAge);
    }

    private double calculatePremium(String policyType, int age) {
        double baseRate;

        if (policyType.equalsIgnoreCase("Auto")) {
            baseRate = 1200;
        } else if (policyType.equalsIgnoreCase("Home")) {
            baseRate = 900;
        } else if (policyType.equalsIgnoreCase("Life")) {
            baseRate = 1500;
        } else {
            baseRate = 1000;
        }

        if (age < 25) {
            baseRate += 300;
        } else if (age > 60) {
            baseRate += 200;
        }

        return baseRate;
    }

    public int getPolicyId() {
        return policyId;
    }

    public String getPolicyType() {
        return policyType;
    }

    public double getPremium() {
        return premium;
    }

    public boolean isActive() {
        return isActive;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void cancelPolicy() {
        isActive = false;
    }

    public void displayInfo() {
        System.out.println("Policy ID: " + policyId +
                " | Type: " + policyType +
                " | Premium: $" + premium +
                " | Active: " + isActive +
                " | Customer ID: " + customerId);
    }
}