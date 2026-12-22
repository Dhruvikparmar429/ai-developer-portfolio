package hashfiles;

import java.util.HashMap;

public class HashMapDemo {

    public static void main(String[] args) {
        HashMap<String,String> map = new HashMap<>();
        map.put("NAME", "Dhruvik");
        map.put("Dept", "CN");
        map.put("Enroll", "7019");
        map.put("Mo", "1234567890");

        System.out.println("Print Elements Only");

        for (String val : map.values()) {
            System.out.println(val);
        }
    }
}