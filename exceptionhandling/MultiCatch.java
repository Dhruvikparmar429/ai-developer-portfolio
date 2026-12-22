package exceptionhandling;

public class MultiCatch {
    
    public static void main(String[] args) {
        int a = 10, b = 0, c;

        int arr[] = {10,2,6,5,6,33};

        try {
            System.out.println(arr[7]);
             
            c = a / b;
            System.out.println("c ="+ c);
        }
        catch (NullPointerException e)
        {
            System.out.println("Null Pointer Exception");
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
