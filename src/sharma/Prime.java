package sharma;
//Prime number program,
import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the nth number to be checked: ");
        int num = sc.nextInt();
        int n = 0;
        while(num != 0){
            n++;
            if(isPrime(n)){
                num--;
            }
        }
        System.out.println(n);

//        boolean flag = false;
//        int c = 2;
//        while(c < num){
//            if (num % c != 0) {
//                c++;
//            } else {
//                System.out.println("The number is not prime");
//                flag = true;
//                break;
//            }
//        }
//        if(!flag){
//            System.out.println("The number is prime");
//        }


    }
    public static boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        int c = 2;
        while(c * c <= n){
            if(n % c == 0){
                return false;
            }
            c++;
        }
        return true;
    }
}
