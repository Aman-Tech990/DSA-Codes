
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class JDBCMemo {

    public static void main(String[] args) {
        try {
            class.forName("com.mysql.cj.java.jdbc.Driver");
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "root", "incapp");
            PreparedStatement ps = c.prepareStatement("Insert into emp_info (eid, name, age, salary) values (?, ?, ?, ?)");

            ps.setString(1, "e_01");
            ps.setString(2, "Aman");
            ps.setInt(3, 35);
            ps.setInt(4, 40000);
            ps.executeUpdate();

            

            System.out.println("Success");
            ResultSet rs = ps.executeQuery();
            if (rs.next())
            c.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    
}
