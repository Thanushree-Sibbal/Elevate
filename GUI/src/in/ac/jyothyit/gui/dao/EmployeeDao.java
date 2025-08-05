package in.ac.jyothyit.gui.dao;

import in.ac.jyothyit.gui.dom.Employee;
import java.util.List;

public interface EmployeeDao {
    public List<Employee> getAllEmployees();
    public int delete(int empId);
    public int update(Employee employee);
    public int insert(Employee employee);
    
    
}
