package sharma;

import java.util.Arrays;
import java.util.Scanner;

public class Anagrams {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String a = scan.next();
        String b = scan.next();
        scan.close();
        boolean ret = isAnagram(a, b);
        System.out.println( (ret) ? "Anagrams" : "Not Anagrams" );
    }
    static boolean isAnagram(String a, String b) {
        a=a.toLowerCase();
        b=b.toLowerCase();

        char[] arr1 = a.toCharArray();
        Arrays.sort(arr1);
        System.out.println(Arrays.toString(arr1));

        char[] arr2 = b.toCharArray();
        Arrays.sort(arr2);
        System.out.println(Arrays.toString(arr2));

        return Arrays.equals(arr1, arr2);

    }
}
