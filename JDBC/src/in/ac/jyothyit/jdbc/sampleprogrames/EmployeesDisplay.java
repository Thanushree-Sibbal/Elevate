//write a java program and display all the details of the employees.
package in.ac.jyothyit.jdbc.sampleprogrames;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.sql.SQLException;
public class EmployeesDisplay {
    public static void main(String args[]) {
        String driver = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/organization";
        String username = "root";
        String password = "";
        String sql ="select * from employees";
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;

        try {
            // load the jdbc driver to JVM
            Class.forName(driver);
            // get the connection
            con = DriverManager.getConnection(url, username, password);
            //create statement object
            st= con.createStatement();
            rs = st.executeQuery(sql);
            while(rs.next())
            {
                System.out.println(
                    rs.getInt("emp_id")+" "+rs.getString("emp_name")+" "+rs.getString("gender"));
            }
            st.close();
            con.close();
        } catch (ClassNotFoundException cnfe) {
            System.out.println(cnfe);
        } catch (SQLException sqle) {
            System.out.println(sqle);
        }
    }}

    





    
