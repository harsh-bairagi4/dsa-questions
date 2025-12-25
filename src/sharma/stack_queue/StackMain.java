package sharma.stack_queue;

public class StackMain {
    public static void main(String[] args) throws StackException {
        Custom_Stack stack = new Custom_Stack(5);

        stack.push(32);
        stack.push(12);
        stack.push(22);

        stack.display();
        System.out.println(stack.pop());

        stack.display();

        System.out.println(stack.peek());
        stack.push(2);
        stack.push(45);
        stack.display();
    }
}
