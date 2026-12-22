package encapsulation;

public class StudentBeen {
    private int id,mo;
    private String name,email,city;

public StudentBeen(int id, int mo, String name, String email, String city) {
        this.id = id;
        this.mo = mo;
        this.name = name;
        this.email = email;
        this.city = city;
    }


    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getMo() {
        return mo;
    }
    public void setMo(int mo) {
        this.mo = mo;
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
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }


}
