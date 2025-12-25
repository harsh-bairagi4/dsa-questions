package sharma;

import java.util.Scanner;

public class LongPressedName {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter the name:");
        String name = sc.next();
        System.out.println(name);
        System.out.print("Enter the typed: ");
        String typed = sc.next();
        System.out.println(typed);
        boolean ans = isLongPressedName(name, typed);
        System.out.println(ans);
    }
    public static boolean isLongPressedName(String name, String typed) {
        int i = 0, j = 0;

        while (j < typed.length()) {
            if (i < name.length() && name.charAt(i) == typed.charAt(j)) {
                i++;
                j++;
            } else if (j > 0 && typed.charAt(j) == typed.charAt(j - 1)) {
                j++;
            } else {
                return false;
            }
        }

        return i == name.length();
    }

}
