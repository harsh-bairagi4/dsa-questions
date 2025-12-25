package sharma.linked_list;

public class Cycle_Linked_List {
    public static void main(String[] args){

    }
    public boolean hasCycle(ListNode head){
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow){
                int length = 0;
                do {
                    slow = slow.next;
                    length++;
                }while (fast != slow);
                System.out.println(length + "is the length of the cycle");
                return true;
            }
        }
        return false;
    }
}
class ListNode{
    int val;
    ListNode next;
    public ListNode(int val){
        this.val  = val;
    }
}
