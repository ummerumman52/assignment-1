import java.util.Scanner;

public class CalculatePercentage
 {
    public static void main(String[] args)
     {
        Scanner read = new Scanner(System.in);
        System.out.println("Enter the total marks: ");
        int totalMarks = read.nextInt();
        System.out.println("Enter the obtained marks: ");
        int obtainedMarks = read.nextInt();
        double percentage = (double) obtainedMarks / totalMarks * 100;
        System.out.println("Percentage: " + percentage + "%");
        read.close();
    }
}
