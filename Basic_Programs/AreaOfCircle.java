package Basic_Programs;

import java.util.Scanner;

public class AreaOfCircle {
    public static void main(String[] args) {
        double pie = 3.14, r, area;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Radius");
        r = sc.nextDouble();
        area = pie * r * r;
        System.out.println("Area Of Circle is :" + area);
    }

}
