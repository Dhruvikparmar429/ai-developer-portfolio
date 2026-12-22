import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;   
import java.sql.Statement;
import java.sql.ResultSet;

public class Prac2 {
    private static  final String url = "jdbc:mysql://localhost:3306/db";
    private static final String username = "abhishek";
    private static final String password = "7065";

        public static void main(String[] args){
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                System.out.println("Driver Loaded");
            }catch(ClassNotFoundException e) {
                System.out.println(e.getMessage());
                System.out.println("Not Loaded");
            }
            String readQuery = "SELECT * FROM emp  WHERE name='Avinash'";

            try (Connection con = DriverManager.getConnection(url, username, password);
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery(readQuery)) {
            System.out.println("\tID\t\tName\t\t\tSalary");
            System.out.println("\t-----------------------------------------");

            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double salary = rs.getDouble("salary");
                System.out.printf("\t%d\t\t%s\t\t%.2f\n", id, name, salary);
            }
        
        }
            catch (SQLException e) {
                System.out.println(e.getMessage()); 
        }

    }
}