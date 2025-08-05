package in.ac.jyothyit.jdbc.sampleprogrames;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;
public class EmployeesByGender {
    public static void main(String args[]) {
        String driver = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/organization";
        String username = "root";
        String password = "";
        
        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        String sql ="select * from employees where gender = ?";
        String gender = null;
        System.out.println("Gender: ");
        Scanner scanner = new Scanner(System.in);
        gender = scanner.next();
        scanner.close();

        try {
            // load the jdbc driver to JVM
            Class.forName(driver);
            // get the connection
            con = DriverManager.getConnection(url, username, password);
            //create statement object
            pst= con.prepareStatement(sql);
            pst.setString(1,gender);
            rs = pst.executeQuery();
            while(rs.next())
            {
                System.out.println(
                    rs.getInt("emp_id")+" "+rs.getString("emp_name")+" "+rs.getString("gender"));
            }
            pst.close();
            con.close();
        } catch (ClassNotFoundException cnfe) {
            System.out.println(cnfe);
        } catch (SQLException sqle) {
            System.out.println(sqle);
        }
    }}

