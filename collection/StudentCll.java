import java.util.ArrayList;

public class StudentCll {
    public static void main(String[] args) {
        Student shiv = new Student(1,"shiv","shiv@gmail.com",1231231231);
        Student dhruvik = new Student(2,"dhruvik","dhruvik@gmail.com",1234567890);
        Student meet = new Student(3,"meet","meet@gmail.com",987654321);

        ArrayList<Student> al = new ArrayList<>();
        al.add(shiv);
        al.add(dhruvik);
        al.add(meet);

    for (Student  s : al) {
            
            System.out.println("Id :" + s.getId());
            System.out.println("Name :" + s.getName());
            System.out.println("Gmail :" + s.getEmail());
            System.out.println("m_no :" + s.getM_no());
            System.out.println("-----------------------------");
        }
    }
}
