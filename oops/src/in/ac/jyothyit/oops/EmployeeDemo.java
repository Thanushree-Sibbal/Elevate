package in.ac.jyothyit.oops;

import java.awt.BorderLayout;

public class EmployeeDemo {
    public static void main(String[] args) {
        Employee e1 = new Employee("thanu","101","F",10000,"thanu@gmail.com");
        Employee e2 = new Employee("priya","102","F",20000,"priya@gmail.com");
        Employee e3 = new Employee("sanjana","103","F",30000,"sanjana@gmail.com");
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);
        
        Employee[] employees = new Employee[3];
        employees[0]= new Employee("ganga","300","F",2346,"ganga@gmail.com");
        employees[1]= new Employee("mounika","302","F",2346,"mounika@gmail.com");
        employees[2]= new Employee("adi","304","M",2346,"adi@gmail.com");
        
        for(Employee e : employees)
            System.out.println(e);
        
    }
    
}
