import java.util.ArrayList;
public class AppManager {
    private ArrayList<App> apps = new ArrayList<>();

    public void addApp(App app) {
        apps.add(app);
    }

    public float getTotalAnnualCost() {
        float total = 0;
        for (App app : apps) {
            total += app.calculateAnnualCost();
        }
        return total;
    }

    public float getWastedMoney() {
        float wasted = 0;
        for (App app : apps) {
            if (app.isWasted()) {
                wasted += app.calculateAnnualCost();
            }
        }
        return wasted;
    }

    public float getWastePercentage() {
        float total = getTotalAnnualCost();
        if (total == 0) return 0;
        return (getWastedMoney() / total) * 100;
    }
}
