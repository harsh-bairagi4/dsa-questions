package sharma.linked_list;

public class Remove_Duplicates_Sorted_List {
    public static void main(String[] args) {
        LL_2 list = new LL_2();
        list.insertFirst(1);
        list.insertFirst(1);
        list.insertFirst(1);
        list.insertFirst(2);
        list.insertFirst(3);
        list.insertFirst(3);
        list.display();
        list.deleteDuplicates();
        list.display();
    }
}
