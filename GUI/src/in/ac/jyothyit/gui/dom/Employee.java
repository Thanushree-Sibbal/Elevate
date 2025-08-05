
package in.ac.jyothyit.gui.dom;

public class Employee {
    private int empId;
    private String empName;
    private String gender;
    private int salary;
    private String email;
    private int deptNo;

    public Employee(int empId, String empName, String gender, int salary, String email, int deptNo) {
        this.empId = empId;
        this.empName = empName;
        this.gender = gender;
        this.salary = salary;
        this.email = email;
        this.deptNo = deptNo;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getDeptNo() {
        return deptNo;
    }

    public void setDeptNo(int deptNo) {
        this.deptNo = deptNo;
    }

    @Override
    public String toString() {
        return "Employee{" + "empId=" + empId + ", empName=" + empName + ", gender=" + gender + ", salary=" + salary + ", email=" + email + ", deptNo=" + deptNo + '}';
    }
    
    
    
}
