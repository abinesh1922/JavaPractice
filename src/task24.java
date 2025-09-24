import java.util.*;
public class task24 {
   public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       int num1 = sc.nextInt();
       int num2 = sc.nextInt();
       //task24 result = new task24();
       fpair(num1, num2);
   }
   public static void fpair(int n, int m) {
        int num1 = 0, num2 = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                num1 += i;
            }
        }
        for (int i = 1; i <= m; i++) {
            if (m % i == 0) {
                num2 += i;
            }
        }
        if ((num1 / n) == (num2 / m)) {
            System.out.println("Friendly pair");
        } else {
            System.out.println("Not a friendly pair");
        }
    }
}
