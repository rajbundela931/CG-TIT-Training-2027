import java.util.Scanner;

public class question1
 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Credit Score (0-900): ");
        int score = sc.nextInt();

        System.out.print("Enter Annual Income (Rs): ");
        double income = sc.nextDouble();

        System.out.print("Enter Debt Ratio (%): ");
        double debtRatio = sc.nextDouble();

        String decision;

        if (score < 0 || score > 900) {
            decision = "Invalid Credit Score";
        } else if (score < 600) {
            decision = "Rejected";
        } else if (score >= 750 && debtRatio <= 40) {
            decision = "Approved (Prime 9.0%)";
        } else if (score >= 600 && score <= 749 && debtRatio <= 35 && income >= 400000) {
            decision = "Approved (Standard 11.5%)";
        } else {
            decision = "Manual Review";
        }

        System.out.println("Loan Decision: " + decision);

        sc.close();
    }
}