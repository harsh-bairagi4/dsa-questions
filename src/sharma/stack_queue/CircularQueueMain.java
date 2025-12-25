package sharma.stack_queue;

public class CircularQueueMain {
    public static void main(String[] args) throws Exception {
        Circular_Queue queue = new Circular_Queue(5);
        queue.insert(21);
        queue.insert(13);
        queue.insert(32);
        queue.insert(11);
        queue.insert(41);
        queue.display();

        System.out.println(queue.remove());
        queue.insert(122);
        queue.display();
    }
}
