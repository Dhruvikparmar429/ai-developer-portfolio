package Basic_Programs;

public class WraperEx {
    public static void main(String[] args) {
        System.out.println("Autoboxing Example");
        int a = 10;
        Integer b;

    b = a; // Autoboxing -- Automatically Convert Primitive To Object Type:

    System.out.println("a ="+ a);
    System.out.println("b ="+ b);
    
    System.out.println("Unboxing Example");
    int x;
    Integer y = 20;

    x = y; // Unboxing -- Automatically Convert Object To Primitive Type
    
    System.out.println("x ="+ x);
    System.out.println("y ="+ y);

    }
}
