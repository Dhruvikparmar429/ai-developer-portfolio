package encapsulation;

public class StudentMain {
    public static void main(String[] args) {
        
        StudentBeen stud1 = new StudentBeen(1, 23456778, "Jhon", "Jhon@email.com", "Vadodara");

        System.out.println("id ="+ stud1.getId());
       System.out.println("mo ="+ stud1.getMo());
       System.out.println("Name ="+ stud1.getName());
       System.out.println("email ="+ stud1.getEmail());
       System.out.println("city ="+ stud1.getCity());
   }
}
