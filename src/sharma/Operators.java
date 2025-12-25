package sharma;

import java.util.Scanner;

public class Operators {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number 1");
        float a = sc.nextFloat();
        System.out.println("Enter the number 2");
        float b = sc.nextFloat();
        System.out.print("Which operation to perform: +, -, *, /, % :  ");
        char op = sc.next().trim().charAt(0);
        if (op == '+'){
            System.out.println(a + b);
        } else if(op == '-'){
            System.out.println(a - b);
        }else if(op == '*'){
            System.out.println(a * b);
        }else if(op == '/'){
            if (b == 0){
                System.out.println("N.D");
            }else {
                System.out.println(a / b);
            }
        } else if (op == '%') {
            System.out.println(a % b);
        }
        else {
            System.out.println("Invalid input");
        }
    }
}
