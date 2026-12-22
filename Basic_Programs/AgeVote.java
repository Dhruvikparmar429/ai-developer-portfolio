package Basic_Programs;

import java.util.Scanner;

public class AgeVote {
    public static void main(String[] args) {
        int age;
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter age" );
        age = sc.nextInt();
        if (age >= 18) {
            System.out.println("aligible for vote");
             }
             {
                System.out.println(" program ends");         
             }
    }
}
