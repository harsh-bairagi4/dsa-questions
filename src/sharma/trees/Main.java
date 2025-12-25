package sharma.trees;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Binary_Tree tree = new Binary_Tree();
        tree.populate(scanner);
        tree.display();
    }
}
