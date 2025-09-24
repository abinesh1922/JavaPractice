import java.util.Scanner;

class task14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int len = sc.nextInt();
        int[] arr = new int[len];
        for(int i=0; i<len; i++) {
            arr[i] = sc.nextInt();
        }
        int even=0, odd=0;
        for(int i=0; i<len; i++) {
            if (arr[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }
        System.out.println(even+" "+ odd);
    }
}