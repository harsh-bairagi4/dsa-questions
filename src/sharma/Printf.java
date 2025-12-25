package sharma;

import java.util.Scanner;
public class Printf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 3; i++){
            String name = sc.next();
            int num = sc.nextInt();
            System.out.printf("%15s %33d", name , num);
        }
        System.out.println();
    }
}
