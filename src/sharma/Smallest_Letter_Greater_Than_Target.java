package sharma;

import java.util.Arrays;
import java.util.Scanner;

public class Smallest_Letter_Greater_Than_Target {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int l = sc.nextInt();
        char[] letters = new char[l];
        for (int i = 0; i < l ; i++){
            letters[i] = sc.next().trim().charAt(0);
        }
        System.out.println(Arrays.toString(letters));
        System.out.println("Enter the target: ");
        char target = sc.next().trim().charAt(0);
        System.out.println(nextGreatestLetter(letters, target));
    }
    public static char nextGreatestLetter(char[] letters, char target) {
        int s = 0;
        int e = letters.length - 1;
        while(s<=e){
            int mid = s + (e -s)/2;
            if(letters[mid]>target){
                e = mid - 1;
            }
            else{
                s = mid + 1;
            }
        }
        return letters[s%letters.length];
    }
}
