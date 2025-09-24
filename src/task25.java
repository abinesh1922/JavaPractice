import java.util.Scanner;

public class task25 {
    static int fact(int n){
        if(n==1){
            return 1;
        }
        else{
            n = fact(n-1)*n;
        }
        return n;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int f =0;
        int sum = 0;
        while(num!=0){
            f = num%10;
            sum=sum+fact(f);
            num=num/10;
        }
        System.out.println(sum);
    }
}
