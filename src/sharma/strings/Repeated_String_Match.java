package sharma.strings;
import java.util.Scanner;

public class Repeated_String_Match {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string a: ");
        String a = sc.next();
        System.out.print("Enter the string b: ");
        String b = sc.next();
        System.out.println(repeatedStringMatch(a, b));
    }
    public static int repeatedStringMatch(String A, String B) {

        int count = 1;
        StringBuilder temp = new StringBuilder(A);

        while(temp.length() < B.length()) {
            temp.append(A);
            count++;
        }

        if(temp.toString().contains(B)) {
            return count;
        }

        if(temp.append(A).toString().contains(B)) {
            return count + 1;
        }

        return -1;
    }
}
