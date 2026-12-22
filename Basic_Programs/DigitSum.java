package Basic_Programs;

import java.util.Scanner;

public class DigitSum {

    public static void main(String[] args) {
        int number, sum = 0;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number:");
        number = sc.nextInt();

        if (number > 0 && number < 1000) {

            while (number > 0) {

                int d = number % 10;
                sum = sum + d;
                number = number / 10;

            }
            System.out.println("Digit sum =" + sum);
        } else {
            System.out.println("Enter Between 0 to 1000");
        }

    }
}
