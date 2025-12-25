package sharma.linked_list;

public class DLL_3 {
   private Node head;

    private int size;
    public DLL_3(){
        this.size = 0;
    }
    public void insertFirst(int val){
        Node node = new Node(val);
        node.prev = null;
        node.next = head;
        if (head != null){
            head.prev = node;
        }
        head = node;
        size++;
    }
    public void insertLast(int val){
        Node node = new Node(val);
        node.next = null;

        Node temp = head;
        if (head==null){
            node.prev = null;
            head = node;
            return;
        }
        while (temp.next != null){
            temp = temp.next;
        }
        node.prev = temp;
        temp.next = node;
    }
    public Node find(int value){
        Node node = head;
        while (node != null){
            if (node.val == value){
                return node;
            }
            node = node.next;
        }
        return null;
    }
    public void insert(int after, int val){
        Node p = find(after);

        if (p==null){
            System.out.println("Does not exist");
            return;
        }
        Node node = new Node(val);
        node.next = p.next;
        p.next = node;
        node.prev = p;
        if (node.next != null){
            node.next.prev = node;
        }
    }
    public int deleteFirst(){
        int value = head.val;
        head = head.next;
        if (head != null){
            head.prev = null;
        }
        size--;
        return value;
    }
    public void display(){
        Node temp = head;
        Node last = null;
        while(temp != null){
            last = temp;
            System.out.print(temp.val+" -> ");
            temp = temp.next;
        }
        System.out.println("END");

        System.out.println("Print in reverse order");
        while(last != null){
            System.out.print(last.val + " -> ");
            last = last.prev;
        }
        System.out.println("START");
    }

    private class Node{
        private int val;
        private Node prev;
        private Node next;

        public Node(int val){
            this.val = val;
        }
        public Node (int val, Node prev, Node next){
            this.val = val;
            this.prev = prev;
            this.next = next;
        }

    }
}
