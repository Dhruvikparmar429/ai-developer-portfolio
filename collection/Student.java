public class Student {
    int id;
    String name,email,m_no;

    public Student() {

    }
    

    public Student(int id, String name, String email, String m_no) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.m_no = m_no;
    }


    public Student(int i, String string, String string2, int j) {
        //TODO Auto-generated constructor stub
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getM_no() {
        return m_no;
    }

    public void setM_no(String m_no) {
        this.m_no = m_no;
    }
    
}
