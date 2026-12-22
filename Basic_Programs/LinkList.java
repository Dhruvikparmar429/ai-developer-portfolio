package Basic_Programs;

import java.util.LinkedList;
import java.util.Scanner;

public class LinkList {
    public static void main(String[] args) {
        int size;
        LinkedList<Integer> list = new LinkedList<>();

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size");
        size = sc.nextInt();

        for (int i = 0; i < size; i++) {
            System.out.println("Enter Item -"+ i);
            list.add(sc.nextInt());
        }

        System.out.println("Elements After Insertion");

        for (int x : list) {
            System.out.println(x + " ");
            
        }

        System.out.println("\nEnetr Position to be remove an elements");
        int pos = sc.nextInt();

        list.remove(pos);

        System.out.println("Elemnts After Deletion");

        for (int x : list) {
            System.out.println(x +" ");
        }
        
        
    }
}
