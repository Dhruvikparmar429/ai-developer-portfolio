package Basic_Programs;
import java.util.Scanner;

public class WeekDays {
    public static void main(String[] args) {
        
        int a;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number ");
        a=sc.nextInt();
        if (a==1) {
            System.out.println("today is mondy");
            
        }
        else if (a==2) {
            System.out.println("today is tus");
        }
        else if (a==3) {
            System.out.println("today is wed");
            
        }
        else if (a==4) {
            System.out.println("toay is thu");
            
        }
        else if (a==5) {
            System.out.println("today is fri");
            
        }
        else if (a==6) {
            System.out.println("today is sat");
            
        }
        else if (a==7) {
            System.out.println("today is sun");
            
        }
        else
        {
            System.out.println("Enter Between 1 to 7");
        }
    }
    
}
