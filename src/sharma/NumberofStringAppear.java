package sharma;

import java.util.Scanner;

public class NumberofStringAppear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the patterns array: ");
        int l = sc.nextInt();
        String[] patterns = new String[l];
        for (int i = 0; i < l; i++){
            patterns[i] = sc.next();
        }
        System.out.print("Enter the word: ");
        String word = sc.next();
        System.out.println(numOfStrings(patterns, word));

    }
    public static int numOfStrings(String[] patterns, String word) {
        int count = 0;

        for(String s : patterns){
            if(word.indexOf(s) != -1)
                count++;
        }
        return count;
    }
}
