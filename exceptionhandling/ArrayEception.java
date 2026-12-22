package exceptionhandling;

public class ArrayEception {
    public static void main(String[] args) {
        int a[] = {34,11,22,33,77,88};

        try {
            System.out.println(a[3]);
            System.out.println(a[4]);
            System.out.println(a[15]);

        }
        catch(IndexOutOfBoundsException e)
        {
            System.out.println(e.getMessage());
            System.out.println("Index Out Of Bound Error:");
        }
        System.out.println("End Of Program");
    }
}
