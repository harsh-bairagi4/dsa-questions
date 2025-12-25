package sharma.recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Linear_Search_List {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++){
            arr[i] =sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        System.out.print("Enter the target: ");
        int target = sc.nextInt();

//        search(arr, target, 0);
//        System.out.println(list);
//        ArrayList<Integer> ans = new ArrayList<>();
//        System.out.println(search2(arr, target, 0, ans));
        System.out.println(search3(arr, target, 0));

    }
    static ArrayList<Integer> list = new ArrayList<>();
    public static void search(int[] arr, int target , int i){
        if (i == arr.length){
            return ;
        }
        if (arr[i] == target){
            list.add(i);
        }
        search(arr, target, ++i);
    }
    public static ArrayList<Integer> search2(int[] arr, int target, int i, ArrayList<Integer> list){
        if (i == arr.length){
            return list;
        }
        if (arr[i] == target){
            list.add(i);
        }
        return search2(arr, target, ++i, list);
    }
    public static ArrayList<Integer> search3(int[] arr, int target, int i){
        ArrayList<Integer> list = new ArrayList<>();
        if (arr.length == i){
            return list;
        }
        if (arr[i] == target){
            list.add(i);
        }
        ArrayList<Integer> ansfrombelow = search3(arr, target, ++i);
        list.addAll(ansfrombelow);

        return list;
    }
}
