import java.util.Scanner; 

public class VariedInputData {
   public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        int average = 0;
        int count = 0;
        int max = 0;
        while(num >= 0){
            average += num;
            count++;
            if(num > max){
                max = num;
            }
            num = input.nextInt();
        }
        System.out.println((average / count) + " " + max);
   }
}