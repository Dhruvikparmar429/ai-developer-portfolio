package Basic_Programs;
import java.util.Scanner;

public class CelToFar {
    public static void main(String[] args) {
        // FORMULA
        // FARENHIT = CELCIUS * 9/5 + 32
        float cel,far;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Celcius");
        cel = sc.nextFloat();
        far = (cel * 9/5) + 32;
        System.out.println("farenhit ="+ far);
        
    }
    
}
