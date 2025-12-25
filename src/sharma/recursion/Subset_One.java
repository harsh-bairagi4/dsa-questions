package sharma.recursion;

import java.util.ArrayList;
import java.util.Scanner;

public class Subset_One {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String s = sc.next();
        stringSet("", s);
        System.out.println();
        stringSetAscii("", s);
        System.out.println();
        ArrayList<String> ans = new ArrayList<>();
        stringSet("", s, ans);
        System.out.println(ans);
        System.out.println(stringSubset("", s));

    }
    public static void stringSet(String p, String up){
        if (up.isEmpty()){
            System.out.print(p + " ");
            return ;
        }
        char ch = up.charAt(0);
        stringSet(p+ch, up.substring(1));
        stringSet(p, up.substring(1));
    }
    public static void stringSet(String p, String up, ArrayList<String> list){
        if (up.isEmpty()){
            list.add(p);
            return ;
        }
        char ch = up.charAt(0);
        stringSet(p+ch, up.substring(1), list);
        stringSet(p, up.substring(1), list);
    }
    public static ArrayList<String> stringSubset(String p, String up){
        ArrayList<String> ans = new ArrayList<>();
        if (up.isEmpty()){
            ans.add(p);
            return ans;
        }
        char ch = up.charAt(0);
        ArrayList<String> left = stringSubset(p+ch, up.substring(1));
        ArrayList<String> right = stringSubset(p, up.substring(1));

        left.addAll(right);
        ans.addAll(left);

        return ans;
    }
    public static void stringSetAscii(String p, String up){
        if (up.isEmpty()){
            System.out.print(p + " ");
            return ;
        }
        char ch = up.charAt(0);
        stringSetAscii(p+ch, up.substring(1));
        stringSetAscii(p, up.substring(1));
        stringSetAscii(p + (ch+0), up.substring(1));
    }
}
