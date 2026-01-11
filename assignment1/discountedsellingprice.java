import java.util.Scanner;
public class discountedsellingprice
{
    public static void main(String[]args)
    {
        Scanner read = new Scanner(System.in);
        System.out.println("Enter the original price");
        double originalprice=read.nextDouble();
        System.out.println("Enter the discounted percentage");
        double discountedpercentage=read.nextDouble();
        double discountedprice=(discountedpercentage/100)*originalprice;
        double discountedsellingprice=originalprice-discountedprice;
        System.out.println("discounted selling price:" + discountedsellingprice);
        read.close();
    }
}