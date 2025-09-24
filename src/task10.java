import java.util.Scanner;

public class task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int len = sc.nextInt();
        int arr[] = new int[len];
        for(int i=0; i< len; i++) {
            arr[i] = sc.nextInt();
        }
        for (int nums:arr) {
            System.out.print(nums);
        }
    }
}
