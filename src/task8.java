import java.util.Scanner;

public class task8 {
    public static void main(String[] args) {
        int[] arr1  = {0, 1, 2, 3, 4};
        int[] arr2 = new int[arr1.length];
        int k=0;
        for(int i=arr1.length-1; i>=0; i--) {
            arr2[i] = arr1[k];
            k++;
        }
        for(int i:arr2) {
            System.out.print(i+" ");
        }
    }
}
