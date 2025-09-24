import java.util.Scanner;
public class task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int sum1 = 0, sum2 = 0;
        for (int i = 1; i <= num1; i++) {
            if (num1 % i == 0) {
                sum1 += i;
            }
        }
        for (int i = 1; i <= num2; i++) {
            if (num2 % i == 0) {
                sum2 += i;
            }
        }
        int r_num1 = sum1 / num1;
        int r_num2 = sum2 / num2;
        if (r_num1 == r_num2) {
            System.out.println("Friendly pair!");
        } else {
            System.out.println("Not a friendly Pair!");
        }
    }
}
