import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int copies = sc.nextInt();
        int price = sc.nextInt();
        int cost = sc.nextInt();

        int profit = (price-cost)*copies-100;

        System.out.println(profit);
    }

}
