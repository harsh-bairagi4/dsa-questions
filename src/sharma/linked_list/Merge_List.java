package sharma.linked_list;

public class Merge_List {
    public static void main(String[] args) {
        LL_2 first = new LL_2();
        LL_2 second = new LL_2();

        first.insertLast(1);
        first.insertLast(3);
        first.insertLast(5);
        first.display();
        second.insertLast(1);
        second.insertLast(2);
        second.insertLast(9);
        second.insertLast(14);
        second.display();
        LL_2 ans = LL_2.mergeTwoLists(first, second);
        ans.display();
    }
}
