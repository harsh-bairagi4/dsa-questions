package sharma.stack_queue;

public class QueueMain {
    public static void main(String[] args) throws Exception {
        CustomQueue queue = new CustomQueue(5);
        queue.insert(4);
        queue.insert(12);
        queue.insert(13);
        queue.insert(21);
        queue.insert(51);

        queue.display();
        System.out.println(queue.remove());
        System.out.println(queue.remove());
        queue.display();
    }
}
