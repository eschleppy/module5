import java.util.Scanner;

public class StringReverser {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      String text = input.nextLine();

      while(!(text.equals("Quit") || text.equals("quit") || text.equals("q"))){
        for(int i = text.length() - 1; i >= 0; i--){
            System.out.print(text.charAt(i));
        }
        System.out.println();
        text = input.nextLine();
      }
   }
}
