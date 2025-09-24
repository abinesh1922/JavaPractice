import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int senior = sc.nextInt();
        int junior = sc.nextInt();

        int senior_tot = (senior*50/100)*6;
        int junior_tot = (junior*40/100)*5;
        float total= senior_tot+junior_tot;
        System.out.printf("%.2f%n",total);
    }
}
