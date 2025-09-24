import java.util.Scanner;

public class task11 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int len = sc.nextInt();
        int []arr = new int[len];
        for(int i=0; i<len; i++) {
            arr[i] = sc.nextInt();
        }
        int max=0;
        for(int i=0;i<len; i++) {
            if(arr[i]>max) {
                max = arr[i];
            }
        }
        System.out.println(max);
    }
}
