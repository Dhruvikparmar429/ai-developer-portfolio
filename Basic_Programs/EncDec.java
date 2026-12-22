package Basic_Programs;
public class EncDec { 
    public static void main(String[] args) {
        int a = 10, b;
        System.out.println("Pre Increment");
        b = ++a;
        System.out.println("a =" + a);
        System.out.println("b =" + b);
        a = 10;
        System.out.println("Post Increment");
        b = a++;
        System.out.println("a =" + a);
        System.out.println("b =" + b);
        a = 10;
        System.out.println("Pre Decrement");
        b = --a;
        System.out.println("a =" + a);
        System.out.println("b =" + b);
        a = 10;
        System.out.println("Post Decrement");
        b = a--;
        System.out.println("a =" + a);
        System.out.println("b =" + b);
    }

}
