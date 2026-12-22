package Basic_Programs;
import java.util.Scanner;

public class UserINput {
    public static void main(String[] args) {
        String s;
        int a;
        float b;
        double c;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String");
        s = sc.nextLine();
        System.out.println("Enter Integer");
        a = sc.nextInt();
        System.out.println("Enter float");
        b = sc.nextFloat();
        System.out.println("Enter Double");
        c = sc.nextDouble();
        System.out.println("String is :" + s);
        System.out.println("Integer is :" + a);
        System.out.println("Float is :" + b);
        System.out.println("Double is :" + c);
    }

}
