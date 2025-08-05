//write a program to find the perimeter and area of the circle when the radius is given
package in.ac.jyothyit.oopsprograms;

public class Circle {
    private int r;
    public Circle(int r)
    {
        this.r=r;
    }
    public double perimeter()
    {
        return 2*Math.PI*r;
    }
    public double area()
    {
        return Math.PI*r*r;
    }
    
}
