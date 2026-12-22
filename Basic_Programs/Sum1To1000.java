package Basic_Programs;

import java.util.Scanner;

public class Sum1To1000 {

     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter an integer between 0 and 1000: ");
        int number = scanner.nextInt();
        
        if (number < 0 || number > 1000) {
            System.out.println("Please enter a valid integer between 0 and 1000.");
            return;
        }
        
        int sum = 0;
        int originalNumber = number;
        
        while (number > 0) {
            int digit = number % 10;
            sum += digit;
            number /= 10;
        }
        
        System.out.println("Sum of digits in " + originalNumber + " is " + sum);
        
        scanner.close();


    }   
}
