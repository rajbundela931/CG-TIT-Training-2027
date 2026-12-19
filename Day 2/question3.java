import java.util.Scanner;

public class question3 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter Room Type (S/D/U): ");
       String roomType = sc.nextLine().toUpperCase();
       System.out.println("Enter Number of Nights: ");
       String noOfNights = sc.nextLine();
       System.out.println("Is it Season? (true/false): ");
       Boolean Season = sc.nextBoolean();
       System.out.println("Is Breakfast Included? (true/false): ");
       Boolean isBreakfastIncluded = sc.nextBoolean();
       System.out.println("Is it a Weekend? (true/false): ");
       Boolean isWeekend = sc.nextBoolean();
      boolean isSaturdayIncluded = false;
      boolean isSundayIncluded = false;
       if(isWeekend){
      System.out.println("Is Saturday Included? (true/false): ");
      isSaturdayIncluded = sc.nextBoolean();
       System.out.println("Is Sunday Included? (true/false): ");
      isSundayIncluded = sc.nextBoolean();
       System.out.println("Is it a Holiday? (true/false): ");

       }
      
        int price = 0;
       if(roomType.equals("S")){
        price = 2500;
       }
         else if(roomType.equals("D")){
          price = 4000;
         }
         else if(roomType.equals("U")){
          price = 7000;
         }
         else{
          System.out.println("Invalid Room Type");
          return;
         }
         if(Season){
          price = price + (price * 25 / 100);
         }
         if(isBreakfastIncluded){
          price = price + 350;
         }
         if(isWeekend){
          if(isSaturdayIncluded){
            price = price + 500;
          }
          if(isSundayIncluded){
            price = price + 500;
          }
         }
         
         System.out.println("Total Price: " + price);
    }
}
