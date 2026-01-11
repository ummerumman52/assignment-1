import java.util.Scanner;
public class calculateoriginalsellingprice
{
    public static void main(String[]args)
    {
        Scanner read = new Scanner(System.in);
        System.out.println("Enter the discounted selling price");
        double discountedsellingprice=read.nextDouble();
        System.out.println("Enter the discounted percentage");
        double discountedpercentage=read.nextDouble();
        double discountedprice=(discountedpercentage/100)*discountedsellingprice/(1-(discountedpercentage/100));
        double originalprice=discountedsellingprice+discountedprice;
        System.out.println("original selling price:" + originalprice);
        read.close();
    }
}
