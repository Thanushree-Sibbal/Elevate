
//constrcutor is a methode which has the same name as the name of class. it is generallu pulic
//constructor dosent return anything, not even void
//it is used to initialize the properties of the class
//constructors maybe overloaded
//it may have 0 or n numer of parameterspackage in.ac.jyothyit.oops;
package in.ac.jyothyit.oops;
public class Student {
    private String usn;
    private String name;
    private String gender;
    private int age;
//write a constructor for this student class
    public Student(String usn, String name, String gender, int age) {
        this.usn = usn;
        this.name = name;
        this.gender = gender;
        this.age = age;
    }
    //write  a method called as toString to display the properties of the class

    @Override
    public String toString() {
        return "Student{" + "usn=" + usn + ", name=" + name + ", gender=" + gender + ", age=" + age + '}';
    }
   
   
}
