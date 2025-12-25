package sharma.stack_queue;

public class DynamicStackMain {
    public static void main(String[] args) throws StackException {
        Custom_Stack stack = new DynamicStack(5);

        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        stack.push(6);
        stack.push(7);
        stack.push(8);
        stack.push(9);
        stack.push(10);
        stack.display();
        System.out.println(stack.peek());
    }
}
