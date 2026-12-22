import java.util.Scanner;

public class question4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double subject1 = sc.nextDouble();
        double subject2 = sc.nextDouble();
        double subject3 = sc.nextDouble();

        sc.close();

        double percentage = (subject1 + subject2 + subject3) / 3.0;
        double score = percentage / 10.0;

        String standing;
        if (subject1 < 40 || subject2 < 40 || subject3 < 40) {
            standing = "Fail";
        } else if (score >= 8.5
                && subject1 >= 50 && subject2 >= 50 && subject3 >= 50) {
            standing = "First Division with Distinction";
        } else if (score >= 6.0) {
            standing = "First Division";
        } else if (score >= 4.0) {
            standing = "Pass";
        } else {
            standing = "Fail";
        }

        System.out.printf(
                "Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",
                percentage, score, standing);
    }
}