package Basic_Programs;
import java.util.Scanner;

public class VolRect {
    public static void main(String[] args) {
        int l,w,h,vol;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Height Width & Length");
        h = sc.nextInt();
        w = sc.nextInt();
        l = sc.nextInt();
        vol = l * w * h;
        System.out.println("Volume Of Rectangle is :"+ vol + "Units");
    }
    
}
