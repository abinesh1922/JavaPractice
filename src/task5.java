import java.util.Scanner;

public class task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int boat_W = sc.nextInt();
        int adult = sc.nextInt();
        int children = sc.nextInt();

        int weight = adult*75 + children*50;
        if(weight <= boat_W) {
            System.out.println("Boat is stable");
        }
        else {
            System.out.println("Boat will drown");
        }
    }
}
