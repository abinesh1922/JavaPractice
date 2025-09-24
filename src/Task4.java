import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int amount = sc.nextInt();
        int interest = sc.nextInt();
        int year = sc.nextInt();

        float tot_interest = year*interest;
        float total = tot_interest+amount;
        float discount = tot_interest*2/100;
        float final_amount = total-discount;
        System.out.printf("%.2f\n", tot_interest);
        System.out.printf("%.2f\n", total);
        System.out.printf("%.2f\n", discount);
        System.out.printf("%.2f\n", final_amount);

    }
}
