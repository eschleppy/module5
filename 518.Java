import java.util.Scanner;

public class CharacterCounter {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      String letter = input.next();
      String txt = input.nextLine();
      int count = 0;
      for(int i = 0; i < txt.length(); i++){
        if(txt.charAt(i) == letter.charAt(0)){
            count++;
        }
      }
      System.out.println(count);
   }
}