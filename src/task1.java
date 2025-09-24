import java.util.Scanner;
public class task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();
        if(input>365){
            int year = input/365;
            int Y_rem = input%365;
            if(Y_rem>7) {
                int week = Y_rem/7;
                int day = week%7;

                System.out.println(year);
                System.out.println(week);
                System.out.println(day);
            }
            else {
                int week = 0;
                int day = Y_rem;

                System.out.println(year);
                System.out.println(week);
                System.out.println(day);
            }

        }
    }
}