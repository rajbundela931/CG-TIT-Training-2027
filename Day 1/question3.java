import java.util.Scanner;

public class question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day: ");
        int day = sc.nextInt();

        System.out.print("Enter month: ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

        int maxDays = 31;
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            maxDays = 30;
        } else if (month == 2) {
            if (isLeap) {
                maxDays = 29;
            } else {
                maxDays = 28;
            }
        }

        if (month < 1 || month > 12 || day < 1 || day > maxDays) {
            System.out.println("Invalid Date");
        } else {
            day++;
            if (day > maxDays) {
                day = 1;
                month++;
                if (month > 12) {
                    month = 1;
                    year++;
                }
            }
            System.out.printf("Next Date: %02d-%02d-%d%n", day, month, year);
        }

        sc.close();
    }
}