import java.util.Scanner; 

public class IntegerStringChecker {
   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);
      String userString;
      boolean allNum = true;

      userString = scnr.next();
      for(int i = 0; i < userString.length(); i++){
        if(!(Character.isDigit(userString.charAt(i)))){
            allNum = false;
            break;
        }
      }
      if(allNum){
        System.out.println("yes");
      }
      else{
        System.out.println("no");
      }
   }
}
