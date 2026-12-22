import java.util.Scanner;

public class question1 {

    static void checkPermissions(int code) {
        if (code < 0 || code > 7) {
            System.out.println("Invalid Code! Enter between 0 and 7.");
            return;
        }

        int[] flags = {1, 2, 4};
        String[] rights = {"View", "Edit", "Delete"};
        boolean[] status = new boolean[3];

        // 1. Iterate through 1, 2, 4 and check true/false
        for (int i = 0; i < flags.length; i++) {
            status[i] = (code & flags[i]) != 0;
            System.out.println(flags[i] + " (" + rights[i] + ") -> " + status[i]);
        }

        // 2. Final conclusion
        System.out.println("\nConclusion:");
        System.out.print("Code " + code + " consists of: ");
        if (code == 0) {
            System.out.println("None");
        } else {
            for (int i = 0; i < flags.length; i++) {
                if (status[i]) {
                    System.out.print(flags[i] + " ");
                }
            }
            System.out.println();
        }

        System.out.println("Code " + code
                + " -> View: " + (status[0] ? "Yes" : "No")
                + " | Edit: " + (status[1] ? "Yes" : "No")
                + " | Delete: " + (status[2] ? "Yes" : "No"));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Permission Code (0-7): ");
        int code = sc.nextInt();

        checkPermissions(code);

        sc.close();
    }
}