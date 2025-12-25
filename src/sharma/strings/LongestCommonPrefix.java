package sharma.strings;

import java.util.Arrays;
import java.util.Scanner;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int n = sc.nextInt();
        String[] arr = new String[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.next();
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(longestCommonPrefix(arr));
    }

    public static String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        StringBuilder ans = new StringBuilder();
        int start = 0;
        int end = strs.length - 1;
        int j = 0;

        while (true) {
            if (j >= strs[start].length() || j >= strs[end].length()) {
                return ans.toString();
            }

            char currentChar = strs[start].charAt(j);

            // Check if the current character is the same for all strings
            for (int i = 0; i <= end; i++) {
                if (j >= strs[i].length() || strs[i].charAt(j) != currentChar) {
                    return ans.toString();
                }
            }

            ans.append(currentChar);
            j++;
        }
    }
}

