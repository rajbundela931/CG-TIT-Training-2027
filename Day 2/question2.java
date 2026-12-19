import java.util.Scanner;

public class question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = sc.nextDouble();

        System.out.print("Enter b: ");
        double b = sc.nextDouble();

        System.out.print("Enter c: ");
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("Not a quadratic equation (a cannot be 0).");
        } else {
            double d = (b * b) - (4 * a * c);
            System.out.printf("Discriminant   : %.2f%n", d);

            if (d > 0) {
                double root1 = (-b + Math.sqrt(d)) / (2 * a);
                double root2 = (-b - Math.sqrt(d)) / (2 * a);
                System.out.println("Root Nature    : Two Distinct Real Roots");
                System.out.printf("Root 1         : %.2f%n", root1);
                System.out.printf("Root 2         : %.2f%n", root2);
            } else if (d == 0) {
                double root = -b / (2 * a);
                if (root == 0) {
                    root = 0; // avoids printing -0.00 when b is 0
                }
                System.out.println("Root Nature    : One Repeated Real Root");
                System.out.printf("Root           : %.2f%n", root);
            } else {
                System.out.println("Root Nature    : Complex (No Real Roots)");
            }
        }

        sc.close();
    }
}