package encapsulation;

public class EnMain {
    public static void main(String[] args) {
        
       
        EnModelMain stud1 = new EnModelMain();
       EnModelMain stud2 = new EnModelMain();


       stud1.setId(1);
       stud1.setMo(234452346);
       stud1.setName("Dhruv");
       stud1.setEmail("Dhruv@getEmail.com");
       stud1.setCity("Surat");
    
    
    
       stud2.setId(2);
       stud2.setMo(234532456);
       stud2.setName("Asraf");
       stud2.setEmail("Asraf@email.com");
       stud2.setCity("Bharuch");
    

       System.out.println("getting students details");

   


       System.out.println("id ="+ stud1.getId());
       System.out.println("mo ="+ stud1.getMo());
       System.out.println("Name ="+ stud1.getName());
       System.out.println("email ="+ stud1.getEmail());
       System.out.println("city ="+ stud1.getCity());
   
   }
       
}    
