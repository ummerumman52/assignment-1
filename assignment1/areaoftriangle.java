import java.util.Scanner;
public class areaoftriangle
{
public static void main(String[] args)
 {
    Scanner read= new Scanner(System.in);
    System.out.println("Enter side a:");
    double a = read.nextDouble();
    System.out.println("Enter side b:");
    double b = read.nextDouble();
    System.out.println("Enter side c:");
    double c = read.nextDouble();
    double s = (a + b + c) / 2;
    double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
    System.out.println("Area of triangle: " + area);
    read.close();
}
}