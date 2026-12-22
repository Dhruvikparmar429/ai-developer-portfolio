

public class car{

    String name ;
    int TopSpeed;

    
    public car(String name, int TopSpeed){
        this.name = name;
        this.TopSpeed = TopSpeed;
    }

    @Override
    public String toString(){

        return "Car Name = " + name + "\n Top Speed = " + String.valueOf(TopSpeed);

    }

    public static void main(String[] args){

        car c1 = new car("exent", 200);
        car c2 = new car("vista", 300);
        car c3 = new car("rolls roice", 500);
        car c4 = new car("farrari", 1000);
        car c5 = new car("buggati", 1500);

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
        System.out.println(c4);
        System.out.println(c5);
  }
}