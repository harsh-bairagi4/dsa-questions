package sharma.linked_list;

public class Main_2 {
    public static void main(String[] args) {
        LL_2 list = new LL_2();
        list.insertFirst(2);
        list.insertFirst(3);
        list.insertFirst(4);
        list.insertFirst(8);
        list.insertLast(15);
        list.insertLast(11);
        list.insert(4, 3);
        list.insert(9, 2);
        list.display();
        System.out.println(list.deleteFirst());
        list.display();
        System.out.println(list.deleteLast());
        list.display();
        System.out.println(list.delete(2));
        list.display();
        list.display();


    }
}
