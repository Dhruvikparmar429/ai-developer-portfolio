package constructors;

public class AddCon {
    int a,b,c;
    AddCon()
    {
        System.out.println("Addition Of Two Numbers Using Constructor And Method");
    }
    AddCon(int a,int b)
    {
        this.a = a;
        this.b = b;
    }
    void sum()
    {
        c = a + b;
    }
    void printsum()
    {
        System.out.println("sum ="+ c);
    }
    public static void main(String[] args) {
        AddCon o1 = new AddCon(6,4);
        AddCon o2 = new AddCon(5,6);
        AddCon o3 = new AddCon();

        o1.sum();
        o1.printsum();

        o2.sum();
        o2.printsum();
    }
}
