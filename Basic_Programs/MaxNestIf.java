package Basic_Programs;
import java.util.Scanner;

public class MaxNestIf {
    public static void main(String[] args) {
        int a,b,c;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number 1:");
        a = sc.nextInt();
        System.out.println("Enter number 2:");
        b = sc.nextInt();
        System.out.println("Enter number 3:");
        c = sc.nextInt();
        if (a > b) {
            if (a > c) {
                System.out.println("a is max");
                
            }
            else
            {
                System.out.println("c is max");
            }
            
        }
        else{
            if (b > c) {
                System.out.println("b is max");
                
            }
            else
            {
                System.out.println("c is max");
            }
        }
    }
}
