package sharma;
import java.util.Scanner;

public class UsdRs {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the amount in Rs: ");
        float rs = sc.nextFloat();
        double usd = rs * 0.012;
        System.out.print("The amount in USD is: " + usd);

    }
}
