package multipleinheritance;

public  class MulIn implements A,B {

    public void showA(){
        System.out.println("Class A");
    }

    public void showB(){
        System.out.println("class B");
    }

    public static void main(String[] args) {
        MulIn m = new MulIn();
        m.showA();
        m.showB();
    }
    
}
