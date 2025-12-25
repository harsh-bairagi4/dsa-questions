package sharma.linked_list;

public class Main_4 {
    public static void main(String[] args) {
        CLL_4 list = new CLL_4();

        list.insert(3);
        list.insert(6);
        list.insert(12);
        list.insert(19);
        list.insert(21);
        list.display();
        list.delete(19);
        list.display();
    }
}
