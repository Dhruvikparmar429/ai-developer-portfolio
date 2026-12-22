package constructors;

public class Parameterized {
    public Parameterized()
    {
        System.out.println("Default Constructor");
    }
    public Parameterized(String Name)
    {
        System.out.println("My Name Is =" + Name);
    }
    void show()
    {
        System.out.println("show called");
    }

    public static void main(String[] args) {
        Parameterized o1 = new Parameterized();
        Parameterized o2 = new Parameterized("Dhruvik");

        o2.show();
    }
}
