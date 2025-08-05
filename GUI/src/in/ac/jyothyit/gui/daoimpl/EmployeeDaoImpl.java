package in.ac.jyothyit.gui.daoimpl;

import in.ac.jyothyit.gui.dao.EmployeeDao;
import in.ac.jyothyit.gui.dom.Employee;
import in.ac.jyothyit.gui.utils.JdbcUtilities;
import java.util.List;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class EmployeeDaoImpl implements EmployeeDao {

    @Override
    public List<Employee> getAllEmployees() {
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;
        String sql = "select * from employees";
        List<Employee> employeeList = new ArrayList<Employee>();
        Employee employee;
        try{
            con = JdbcUtilities.getConnection("company");
            st = con.createStatement();
            rs = st.executeQuery(sql);
            while(rs.next()){
                employee = new Employee(rs.getInt("emp_id"),
                        rs.getString("emp_name"),
                        rs.getString("gender"),
                rs.getInt("salary"),
                rs.getString("email"),
                rs.getInt("dept_no"));
                employeeList.add(employee);
            }
                    
        }
        catch(SQLException sqle){
            System.out.println("EmployeeDaoImpl - getAllEmployees "+sqle);
        }
        System.out.println("no.of rows ="+ employeeList.size());
        return employeeList;
    }

    @Override
    public int delete(int empId) {
        Connection con = null;
        PreparedStatement pst = null;
        String sql ="delete from employees where emp_id=?";
        int n =0;
        try{
            con =JdbcUtilities.getConnection("company");
            pst = con.prepareStatement(sql);
            pst.setInt(1, empId);
            n = pst.executeUpdate();
            
        }
        catch(SQLException sqle){
            System.out.println("EmployeeDaoImpl delete"+sqle);
            
        }
       return n;
    }

    @Override
    public int update(Employee employee) {
        
       return 0;
    }

    @Override
    public int insert(Employee employee) {
        Connection con = null;
        PreparedStatement pst = null;
        String sql = "insert into employees values(?,?,?,?,?,?)";
        int n=0;
        try{
            con = JdbcUtilities.getConnection("company");
            pst = con.prepareStatement(sql);
            pst.setInt(1,employee.getEmpId());
            pst.setString(2,employee.getEmpName());
            pst.setString(3,employee.getGender());
            pst.setInt(4,employee.getSalary());
            pst.setString(5, employee.getEmail());
            pst.setInt(6,employee.getDeptNo());
            n = pst.executeUpdate();
            
        }
        catch(SQLException sqle){
            System.out.println("EmployeeDaoImpl Insert"+sqle);
        }
                
        
    return n;
    }
    
}
