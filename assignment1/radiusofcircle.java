import java.util.Scanner;

public class radiusofcircle
{
    public static void main(String[] args)
    { 
        Scanner read = new Scanner (System.in);
        System.out.println("Enter radius of circle");
        double radius = read.nextDouble();
        double area = Math.PI*radius*radius;
        System.out.println("Area of circle: "+area);
        double circumference = 2*Math.PI*radius;
        System.out.println("Circumference of circle: " + circumference);
        read.close();
    }
}