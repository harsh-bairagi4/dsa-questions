package sharma.linked_list;

public class Recursive_Insertion {
    public static void main(String[] args) {
        LL_2 list = new LL_2();
        list.insertFirst(2);
        list.insertFirst(3);
        list.insertFirst(4);
        list.insertFirst(8);
        list.insertRec(11, 3);
        list.display();
    }
}

