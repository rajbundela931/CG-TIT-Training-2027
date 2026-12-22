import java.util.Scanner;

public class question14 {

    static void calculateArrival(int hour, int minute, int duration) {
        int totalMinutes = (hour * 60 + minute) + duration;

        int days = totalMinutes / 1440;       
        int remaining = totalMinutes % 1440;

        int arrHour = remaining / 60;
        int arrMinute = remaining % 60;

        if (days == 0) {
            System.out.printf("Arrival Time: %02d:%02d%n", arrHour, arrMinute);
        } else if (days == 1) {
            System.out.printf("Arrival Time: %02d:%02d (+1 day)%n", arrHour, arrMinute);
        } else {
            System.out.printf("Arrival Time: %02d:%02d (+%d days)%n", arrHour, arrMinute, days);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter departure hour (0-23): ");
        int hour = sc.nextInt();

        System.out.print("Enter departure minute (0-59): ");
        int minute = sc.nextInt();

        System.out.print("Enter travel duration (minutes): ");
        int duration = sc.nextInt();

        calculateArrival(hour, minute, duration);

        sc.close();
    }
}