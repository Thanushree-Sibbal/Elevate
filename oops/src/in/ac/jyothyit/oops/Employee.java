//write a class called as employee which has attriutes employee name, employee id, gender,salary,email.
//write the fully parameterized constructor
//write the toString method
//write employeeDemo class. create 3 employees (ojects) and display the properties
//create an array of employee with 4 elements
package in.ac.jyothyit.oops;

public class Employee {
        private String empName;
        private String empId;
        private String gender;
        private int salary;
        private String email;

    public Employee(String empName, String empId, String gender, int salary, String email) {
        this.empName = empName;
        this.empId = empId;
        this.gender = gender;
        this.salary = salary;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Employee{" + "empName=" + empName + ", empId=" + empId + ", gender=" + gender + ", salary=" + salary + ", email=" + email + '}';
    }
        
}

