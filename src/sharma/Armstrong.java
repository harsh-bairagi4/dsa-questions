package sharma;

import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(armstrong(num));
    }
    static boolean armstrong(int num){
        int original = num;
        int sum = 0;
        while(num>0){
            int rem = num%10;
            sum = sum + rem*rem*rem;
            num = num/10;
        }
     return original==sum;
    }
}
