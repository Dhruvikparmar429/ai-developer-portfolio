package COLLECTION;

import java.util.ArrayList;

public class ArryListDemo {
    public static void main(String[] argm) {

        ArrayList<Integer> al = new ArrayList<>();

        al.add(10);

        for (int x : al) {
            System.out.println(x);
        }
    }
}