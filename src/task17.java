import java.util.Scanner;

public class task17 {
    static void secondMax(int arr[], int len) {
        int first=0, second=0;
        for(int i=0; i<len; i++) {
            if(arr[i]>first) {
                second = first;
                first = arr[i];
            }
            else if (arr[i]>second) {
                second = arr[i];
            }
        }
        System.out.println(second);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int len = sc.nextInt();
        int[] arr = new int[len];
        for (int i = 0; i < len; i++) {
            arr[i] = sc.nextInt();
        }
        secondMax(arr, len);
    }
}
