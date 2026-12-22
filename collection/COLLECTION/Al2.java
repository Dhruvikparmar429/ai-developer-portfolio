package COLLECTION;

import java.util.ArrayList;
import java.util.Scanner;

public class Al2 {
    public static void main(String[] args) {
        int i,size;

        ArrayList<Integer> al = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Array Of Size");
        size = sc.nextInt();

        System.out.println("Enter Array Elements");
        for(i = 1; i < size; i++) {
            al.add(sc.nextInt());
            
        }
        System.out.println("Array Elements Are");

        for (int x : al) {
            System.out.println(x+" ");
            
        }
    }
    
}
