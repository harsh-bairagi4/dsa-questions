package sharma.stack_queue;
import java.util.Stack;

public class QueueUsingStack {
    public static void main(String[]args) throws Exception {
        Stack<Integer> stack = new Stack<>();
        stack.push(5);
        System.out.println(stack.pop());
        QueueStack obj = new QueueStack();
        obj.add(3);
        obj.add(13);
        obj.add(23);
        obj.add(33);
        System.out.println(obj.peek());
        System.out.println(obj.remove());
        obj.add(43);
        System.out.println(obj.remove());

    }
}
class QueueStack{
    private Stack<Integer> first;
    private Stack<Integer> second;

    public QueueStack(){
        first = new Stack<>();
        second = new Stack<>();
    }
    public void add(int item){
        first.push(item);
    }
    public int remove() throws Exception{
        while(!first.isEmpty()){
            second.push(first.pop());
        }
        int removed = second.pop();

        while(!second.isEmpty()){
            first.push(second.pop());
        }
        return removed;
    }
    public int peek() throws Exception{
        while(!first.isEmpty()){
            second.push(first.pop());
        }
        int peeked = second.peek();

        while(!second.isEmpty()){
            first.push(second.pop());
        }
        return peeked;
    }
    public boolean isEmpty(){
        return first.isEmpty();
    }

}
