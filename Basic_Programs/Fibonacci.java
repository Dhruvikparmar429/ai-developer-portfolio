package Basic_Programs;
import java.util.*;
public class Fibonacci {
    
    public static void main(String[] args) {
        int n = 10;
        int a =0;
        int b = 1;

        System.out.println("Fibonacci Series");

        for (int i = 1; i <= n; i++) {
            System.out.println(a + " ");

            int sum = a + b;
            a = b;
            b = sum;
        }
    }
}
