package sharma.linked_list;

public class LL_2 {

    private Node head;
    private Node tail;

    private int size;

    public LL_2(){
        this.size = 0;

    }
    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;

        head = node;
        if(tail == null){
            tail = head;
        }
         size += 1;
    }
    public void insertLast(int val){
        if (tail==null){
            insertFirst(val);
            return;
        }
        Node node = new Node(val);
        tail.next = node;
        tail = node;
        size += 1;
    }
    public void insert(int val, int index){
        if (index == 0){
            insertFirst(val);
            return;
        }
        if (index == size){
            insertLast(val);
            return;
        }
        Node temp = head;

        for (int i = 1; i < index; i++){
            temp = temp.next;
        }
        Node node = new Node(val, temp.next);
        temp.next = node;
        size += 1;

    }
    public Node find(int value){
        Node node = head;
        while (node != null){
            if (node.value == value){
                return node;
            }
            node = node.next;
        }
        return null;
    }
    public int deleteFirst(){
        int value = head.value;
        head = head.next;
        if (head == null){
            tail = null;
        }
        size--;
        return value;
    }
    public int delete(int index){
        if (index == 0){
            return deleteFirst();
        }
        if (index == size-1){
            return deleteLast();
        }
        Node prev = get(index-1);
        int value = prev.next.value;
        prev.next = prev.next.next;
        size--;
        return value;

    }
   public Node get(int index){
        Node temp = head;
        for (int i = 0; i < index; i++){
            temp = temp.next;
        }
        return temp;
   }
   public int deleteLast(){
        if (size<= 1){
            return deleteFirst();
        }
        Node secondLast = get(size - 2);
        int val = tail.value;
        tail = secondLast;
        tail.next = null;
        size--;
        return val;
   }

    public void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.println("END");
    }
    public void insertRec(int val, int index){
        head = recursiveInsertion(val, index, head);
    }
    private Node recursiveInsertion(int val, int index, Node n){
        if (index>size){
            throw new ArrayIndexOutOfBoundsException("Index is greater than the size of the list");
        }
        if (index==0){
            Node node = new Node(val);
            node.next = n;
            size++;
            return node;
        }
        n.next =  recursiveInsertion(val, --index, n.next);
        return n;
    }
    public void deleteDuplicates(){
        Node temp = head;
        while(temp.next != null){
            if (temp.value == temp.next.value){
                temp.next = temp.next.next;
                size--;
            }else{
                temp = temp.next;
            }
        }
        tail = temp;
        tail.next = null;
    }
    public static LL_2 mergeTwoLists(LL_2 one, LL_2 two){
        Node temp_1 = one.head;
        Node temp_2 = two.head;

        LL_2 ans = new LL_2();

        while(temp_1 != null && temp_2 != null){
            if(temp_1.value < temp_2.value){
                ans.insertLast(temp_1.value);
                temp_1 = temp_1.next;
            }
            else{
                ans.insertLast(temp_2.value);
                temp_2 = temp_2.next;
            }
        }
        while(temp_1 != null){
            ans.insertLast(temp_1.value);
            temp_1 = temp_1.next;
        }
        while(temp_2 != null){
            ans.insertLast(temp_2.value);
            temp_2 = temp_2.next;
        }
        return ans;
    }

    private class Node{
        private int value;
        private Node next;

        public Node(int value){
            this.value = value;
        }
        public Node(int value, Node next){
            this.value = value;
            this.next = next;
        }


    }
}
