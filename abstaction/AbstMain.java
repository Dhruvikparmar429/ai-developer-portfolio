package abstaction;

public class AbstMain extends AbstractDemo {

    void display()
    {
        System.out.println("display called");
    }

    public static void main(String[] args) {
        
        AbstMain ab = new AbstMain();
        ab.show();
        ab.display();
    }
    
}

