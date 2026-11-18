import java.util.Scanner;

public class RemoveSpaces {
   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);
      String userString = scnr.nextLine();
      String result = "";
     
      for (int i = 0; i < userString.length(); i++) {
         if (userString.charAt(i) != ' ') {
            result += userString.charAt(i);
         }
      }
      System.out.println(result);
   }
}