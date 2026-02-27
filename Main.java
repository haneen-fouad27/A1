//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        int x;
//        Scanner in=new Scanner(System.in);
//        System.out.println("enter the number of apps");
//        x= in.nextInt();
//        float totalAnnual=0;
//        float wastedMoney=0;
//        float wastePercentage=0;
//        for (int i=0;i<x;i++){
//
//            in.nextLine();
//            System.out.println("Name of app: ");
//             String name=in.nextLine();
//            System.out.println("monthly cost");
//           float monthly_cost= in.nextFloat();
//            System.out.println("months Used");
//             int monthsUsed=in.nextInt();
//            if(monthsUsed>12){
//                System.out.println("Error in months");
//                break;
//            }
//            System.out.println("Do you use this app(Yes/No)");
//             String usageStatus= in.next();
//            System.out.println("your rate(1-5)");
//             float rating=in.nextFloat();
//            if (rating>5){
//                System.out.println("Invalid rating");
//                break;
//            }
//
//            float annualCost=monthsUsed*monthly_cost;
//            totalAnnual+=annualCost;
//             if(usageStatus.equalsIgnoreCase("No")||rating<=2){
//                 wastedMoney += annualCost;
//             };
//
//             if(totalAnnual>0) {
//                 wastePercentage = (wastedMoney / totalAnnual) * 100;
//             }
//        }
//        System.out.println("Total Annual Cost: " + totalAnnual);
//        System.out.println("Wasted Money: " +wastedMoney);
//        System.out.println("Waste Percentage: " +wastePercentage +"%");
//
//    }
//}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        AppManager manager = new AppManager();

        System.out.println("Enter number of apps:");
        int x = in.nextInt();

        for (int i = 0; i < x; i++) {

            in.nextLine();

            System.out.println("Name of app:");
            String name = in.nextLine();

            System.out.println("Monthly cost:");
            float monthlyCost = in.nextFloat();

            System.out.println("Months used:");
            int monthsUsed = in.nextInt();

            if (monthsUsed > 12) {
                System.out.println("Invalid months!");
                return;
            }

            System.out.println("Do you use this app (Yes/No):");
            String usageStatus = in.next();

            System.out.println("Your rating (1-5):");
            float rating = in.nextFloat();

            if (rating > 5) {
                System.out.println("Invalid rating!");
                return;
            }

            App app = new App(name, monthlyCost, monthsUsed, usageStatus, rating);
            manager.addApp(app);
        }

        System.out.println("Total Annual Cost: " + manager.getTotalAnnualCost());
        System.out.println("Wasted Money: " + manager.getWastedMoney());
        System.out.println("Waste Percentage: " + manager.getWastePercentage() + "%");
    }
}