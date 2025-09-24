import java.util.Scanner;

public class temp2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=0; i<t; i++) {
            boolean a= false;
            int len = sc.nextInt();
            int target = sc.nextInt();
            int arr[] = new int[len];
            for(int j=0; j<len; j++){
                arr[i] = sc.nextInt();
            }
            for(int j=0; j<len; j++){
                if(arr[i]==target){
                    System.out.println("YES");
                    a = true;
                }
            }
            if(a==false){
                System.out.println("NO");
            }
        }
    }
}
