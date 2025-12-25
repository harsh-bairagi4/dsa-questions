package sharma.linked_list;

public class Main_3 {
    public static void main(String[] args) {
        DLL_3 list = new DLL_3();
        list.insertFirst(2);
        list.insertFirst(3);
        list.insertFirst(31);
        list.insertFirst(13);

        list.insertLast(44);
        list.insertLast(21);

        list.display();
        list.insert(31, 65);
        System.out.println(list.deleteFirst() + " is the deleted node");
        list.display();
    }
}
