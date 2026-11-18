import java.util.Scanner;

public class Max {
   
   public int findMax() {
      Scanner input = new Scanner(System.in);
      int num = input.nextInt();
      int max = num;
      while(num != 0){
        if(num > max){
            max = num;
        }
        num = input.nextInt();
      }
      return max;   
   }
   
   public static void main(String[] args) {
      Max test = new Max();
      System.out.println(test.findMax());
   }
}
