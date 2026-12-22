import java.util.Scanner;

class Calculator {
    public void selectMode() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Season (S for Summer / W for Winter): ");
        char season = Character.toUpperCase(sc.next().charAt(0));

        System.out.print("Enter Room Temperature (in C): ");
        double temp = sc.nextDouble();

        String mode;
        String targetTemp;

        switch (season) {
            case 'S':
                mode = (temp > 28) ? "High Cool" : (temp >= 23) ? "Eco Cool" : "Fan Only";
                targetTemp = (temp > 28) ? "24 C" : (temp >= 23) ? "25 C" : "Room Temp";
                break;

            case 'W':
                mode = (temp < 16) ? "High Heat" : (temp <= 22) ? "Eco Heat" : "Fan Only";
                targetTemp = (temp < 16) ? "22 C" : (temp <= 22) ? "20 C" : "Room Temp";
                break;

            default:
                System.out.println("Invalid Season. Please enter S or W.");
                sc.close();
                return;
        }

        System.out.println("Season           : " + (season == 'S' ? "Summer" : "Winter"));
        System.out.println("Room Temperature : " + temp + " C");
        System.out.println("Active Mode      : " + mode);
        System.out.println("Recommended Temp : " + targetTemp);

        sc.close();
    }
}

public class question2 {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        calc.selectMode();
    }
}