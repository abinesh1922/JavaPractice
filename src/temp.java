import java.util.Scanner;

public class temp {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=0; i<t; i++) {
            int jars = sc.nextInt();
            System.out.println(jars*2);
        }
    }
}
