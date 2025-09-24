import java.util.Scanner;

public class task21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of items:");
        int items = sc.nextInt();
        System.out.println("Enter the single item heating time:");
        float time = sc.nextInt();
        if(items==2){
            time+= time/2;
        } else if (items==3) {
            time+=time;
        }
        if (items<=3) {
            System.out.println("The recommended heating time is "+time);
        }
        else {
            System.out.println("Heating more than three items at once is not recommended...");
        }
    }
}