import java.util.Scanner;

public class question15 {

    static void assignPriority(String fragile, String perishable, String express, double distance) {
        int score = 0;

        if (fragile.equalsIgnoreCase("Yes")) {
            score += 40;
        }
        if (perishable.equalsIgnoreCase("Yes")) {
            score += 50;
        }
        if (express.equalsIgnoreCase("Yes")) {
            score += 30;
        }
        if (distance > 200) {
            score += 20;
        }

        String tier;
        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score + " | Tier: " + tier);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Fragile (Yes/No): ");
        String fragile = sc.next();

        System.out.print("Perishable (Yes/No): ");
        String perishable = sc.next();

        System.out.print("Express (Yes/No): ");
        String express = sc.next();

        System.out.print("Distance (km): ");
        double distance = sc.nextDouble();

        assignPriority(fragile, perishable, express, distance);

        sc.close();
    }
}