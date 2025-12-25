package sharma.recursion;

import java.util.ArrayList;
import java.util.Scanner;

public class Dice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the target: ");
        int target = sc.nextInt();
        dice("", target);
        System.out.println(dice2("", target));
        System.out.println(diceFace("", target, 8));
    }
    static void dice(String p, int target){
        if (target == 0){
            System.out.println(p);
            return;
        }
        for (int i = 1; i <= target; i++){
            dice(p+i, target-i);
        }
    }
    static ArrayList<String> dice2(String p, int target){
        if (target == 0){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list = new ArrayList<>();
        for (int i = 1; i <= 6 && i <= target;
             i++){
           list.addAll(dice2(p+i, target - i));
        }
        return list;
    }
    static ArrayList<String> diceFace(String p, int target, int face){
        if (target == 0){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list = new ArrayList<>();
        for (int i = 1; i <= face && i <= target; i++){
           list.addAll(diceFace(p+i, target - i, face));
        }
        return list;
    }
}
