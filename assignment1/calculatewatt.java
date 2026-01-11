import java.util.Scanner;
public class calculatewatt 
{
    public static void main(String[]args)
    {
        Scanner read = new Scanner(System.in);
        System.out.println("Enter the voltage");
        double voltage=read.nextDouble();
        System.out.println("Enter the current");
        double current=read.nextDouble();
        double watt=voltage*current;
        System.out.println("watt:" + watt);
        read.close();
    }
}