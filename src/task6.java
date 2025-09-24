import java.util.Scanner;
public class task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        int a = ch;
        if (a>64 && a<123) {
            if (a>64 && a<97) {
                if(ch == 'a' || ch == 'e' || ch =='i' || ch == 'o' || ch == 'u') {
                    System.out.println("Vowels");
                }
                else {
                    System.out.println("Consonent");
                }
            }
            if (a>96 && a<123) {
                if (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                    System.out.println("Vowels");
                } else {
                    System.out.println("Consonent");
                }
            }
        }
        else {
            System.out.println("Special Letter");
        }
    }
}
