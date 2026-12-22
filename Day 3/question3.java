import java.util.Scanner;

public class question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       int View = 1;
       int Edit = 2;
       int Delete = 4;
       
       System.out.println("Enter the number for permission from (0-7): ");
       int code = sc.nextInt();
       if(code < 09){
        System.out.println("Invalid code");
       }else {
        String view = ((code & View ) != 0 ? "Yes" : "No");
        String edit = ((code & Edit ) != 0 ? "Yes" : "No");
        String delete = ((code & Delete) != 0 ? "Yes" : "No");
        System.out.println("Code " + code
                    + " -> View: " + view
                    + " | Edit: " + edit
                    + " | Delete: " + delete);
       }
            sc.close();
           }
}