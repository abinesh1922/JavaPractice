import java.util.Scanner;

class task18 {
    static void removeDupl(int arr[], int len) {
        int index = 1;
        for(int i=1; i<len; i++) {
            if(arr[i]!=arr[i-1]) {
                arr[index] = arr[i];
                index++;
            }
        }
        for(int i=0; i<index; i++) {
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int len = sc.nextInt();
        int []arr = new int[len];
        for(int i=0; i<len; i++) {
            arr[i] = sc.nextInt();
        }
        removeDupl(arr, len);
    }
}