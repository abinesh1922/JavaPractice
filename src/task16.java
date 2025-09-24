import java.util.Scanner;
public class task16 {
    static void arrSearch(int[] arr, int len, int target) {
        for(int i=0; i<len; i++) {
            if(target==arr[i]) {
                System.out.println(target+"-Index: "+i);
                break;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int len = sc.nextInt();
        int []arr = new int[len];
        for(int i=0; i<len; i++) {
            arr[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        arrSearch(arr, len, target);
    }
}
