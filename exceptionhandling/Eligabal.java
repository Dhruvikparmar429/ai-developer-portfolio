package exceptionhandling;

import java.util.Scanner;

public class Eligabal {
    
    public static void main(String[] args) {
        
        int age;

        Scanner sc = new Scanner(System.in);

        System.out.println(("Enter Age"));
        age = sc.nextInt(age);

        if (age < 18) {

            Throw New ArithmeticException ("You Are Hot Eligible");

        }

        else{
            System.out.println("you are eligible");
        }
    }
}
