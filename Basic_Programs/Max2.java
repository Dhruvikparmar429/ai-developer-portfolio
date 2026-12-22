package Basic_Programs;
import java.util.Scanner;

public class Max2 {
    public static void main(String[] args) {
        int n1,n2;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no 1:");
        n1 = sc.nextInt();
        System.out.println("Enter no 2:");
        n2 = sc.nextInt();
        if (n1 > n2) {
            System.out.println("n1 is max");
            
        }
        else
    {
        System.out.println("n2 is max");
    }
    }
}
