package Basic_Programs;

import java.util.Scanner;

public class RevDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        int reversnum = 0 ;

        while (num != 0) {
            reversnum = reversnum * 10;
            reversnum = reversnum + num % 10;
            num = num / 10;

        }
        System.out.println("Revers Number:"+reversnum);
    }
}
