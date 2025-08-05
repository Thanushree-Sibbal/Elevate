//Write a program to accept the employee id, and delete that employee 
package in.ac.jyothyit.jdbc.sampleprogrames;
import java.sql.PreparedStatement;
import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;
public class EmployeeDelete {
    public static void main(String args[]) {
        String driver = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/organization";
        String username = "root";
        String password = "";
        
        Connection con = null;
        PreparedStatement pst = null;
        String sql ="delete from employees where emp_id = ?";
        int emp;
        System.out.println("emp_id: ");
        Scanner scanner = new Scanner(System.in);
        emp = scanner.nextInt();
        scanner.close();

        try {
            // load the jdbc driver to JVM
            Class.forName(driver);
            // get the connection
            con = DriverManager.getConnection(url, username, password);
            //create statement object
            pst= con.prepareStatement(sql);
            pst.setInt(1,emp);
            int n = pst.executeUpdate();
            if(n==1)
                System.out.println("Delete successful");
            else
                System.out.println("not found");
            pst.close();
            con.close();
        } catch (ClassNotFoundException cnfe) {
            System.out.println(cnfe);
        } catch (SQLException sqle) {
            System.out.println(sqle);
        }
    }}




