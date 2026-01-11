import java.util.Scanner;
public class calculateareaoftrapezoid 
{
    public static void main(String[]args)
    {
        Scanner read = new Scanner(System.in);
        System.out.println("Enter the length of the first parallel side:");
        double a = read.nextDouble();
        System.out.println("Enter the length of the second parallel side:");
        double b = read.nextDouble();
        System.out.println("Enter the height of the trapezoid:");
        double h = read.nextDouble();
        double k = ((a + b) / 2) * h;
        System.out.println("Area of the trapezoid: " + k);
        read.close();
    }

}