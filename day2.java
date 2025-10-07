
import java.util.Scanner;

public class day2 {
   public day2() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.println("Enter a number: ");
      int var2 = var1.nextInt();

      for(int var3 = 1; var3 <= 100; ++var3) {
         if (var3 % 2 == 0) {
            System.out.println("" + var3 + " is even");
         }
      }

      var1.close();
   }
}
