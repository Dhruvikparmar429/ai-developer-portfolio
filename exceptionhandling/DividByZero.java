package exceptionhandling;

import java.util.Scanner;

public class DividByZero {
    public static void main(String[] args) {
        int a, b, c;
        System.out.println("Enter Two Numbers:");
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        b = sc.nextInt();

        try {
            c = a / b;
            System.out.println("Division Is:" + 6);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println("Cannot Divided By Zero");
        } finally {
            System.out.println("Finally Excuted");
        }
        System.out.println("End Of The Program");
    }
}