import java.util.Scanner;

public class task22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int treeNum = sc.nextInt();
        int rows_t = (treeNum-1)/cols + 1;
        int cols_t = (treeNum-1)%cols + 1;
        if((rows-2) == rows_t) {
            System.out.println("It is a Mango tree!!!");
        }
        else if(cols-1-(cols-2)==cols_t) {
            System.out.println("It is a Mango tree!!!");
        } else if (cols-2 == cols_t) {
            System.out.println("It is a Mango tree!!!");
        }
        else {
            System.out.println("It is not a Mango tree");
        }
    }
}
