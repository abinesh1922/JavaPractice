import java.util.Scanner;

public class task15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int len = sc.nextInt();
        int []arr = new int[len];
        for(int i=0; i<len; i++) {
            arr[i] = sc.nextInt();
        }
        int temp=0;
        for(int i=0; i<=len/2; i++) {
           temp = arr[i];
           arr[i] = arr[len-1-i];
            arr[len-1-i] = temp;
        }
        for(int x:arr) {
            System.out.print(x);
        }
    }
}
