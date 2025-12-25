package sharma;
//Odd-Even program run until user press 0
import java.util.Scanner;

public class EvenOdd2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.print("Enter the number: ");
            int num = sc.nextInt();
            if (num == 0){
                break;
            }
            if(num%2==0){
                System.out.println("The number is even");
            }
            else {
                System.out.println("The number is odd");
            }


        }
    }
}
