package sharma;

import java.util.Scanner;

public class PrimeFunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number to be checked: ");
        int num = sc.nextInt();
        prime(num);
    }
    static void prime(int num){
        int c = 2;
        boolean check = false;
        while(num>c){
            if(num%c==0){
                System.out.println(num + " is Not Prime");
                check = true;
                break;
            }
            c++;
        }
        if(!check){
            System.out.println(num + " is Prime");
        }

    }
}
