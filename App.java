public class App {
    private String name;
    private float monthlyCost;
    private int monthsUsed;
    private String usageStatus;
    private float rating;

    public App(String name, float monthlyCost, int monthsUsed, String usageStatus, float rating) {
        this.name = name;
        this.monthlyCost = monthlyCost;
        this.monthsUsed = monthsUsed;
        this.usageStatus = usageStatus;
        this.rating = rating;
    }

    public float calculateAnnualCost() {
        return monthlyCost * monthsUsed;
    }

    public boolean isWasted() {
        return usageStatus.equalsIgnoreCase("No") || rating <= 2;
    }
}
