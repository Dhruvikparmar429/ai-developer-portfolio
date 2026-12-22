
package hashfiles;
                                                   
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class HashSetDemo {
    public static void main(String[] args) {
        int size;

        Scanner sc = new Scanner(System.in);
      HashSet<String> city = new HashSet<>();
        System.out.println("Entere Size");
        size=sc.nextInt();

        for (int i = 1; i < size; i++) {
            System.out.println("Enter city"+ i);
            city.add(sc.next());
        }
        System.out.println("Elements In Hashset");
        for (String x : args) {
            System.out.println(x+" ");
            
        }
    }
    
}
