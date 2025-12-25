package sharma;
import java.util.Scanner;

public class CommissionP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Commission Amount");
        double a = sc.nextDouble();
        System.out.println("Enter the Total Sales");
        double b = sc.nextDouble();
        double cr = (a/b)*100;
        System.out.println("The commission percentage "+ cr +"%");
    }
}
