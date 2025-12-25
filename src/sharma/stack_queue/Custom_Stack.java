package sharma.stack_queue;

public class Custom_Stack {
    protected int[] data;
    private static final int DEFAULT_SIZE = 10;
    int ptr = -1;

    public Custom_Stack(){
        this(DEFAULT_SIZE);
    }
    public Custom_Stack(int size){
        this.data = new int[size];
    }
    public boolean push(int item){
        if(isFull()){
            System.out.println("Stack is full");
            return false;
        }
        data[++ptr] = item;
        return true;
    }
    public int pop() throws StackException{
        if (isEmpty()){
            throw new StackException("Cannot pop from an empty stack!!");
        }
        return data[ptr--];
    }
    public int peek() throws StackException{
        if (isEmpty()){
            throw new StackException("Cannot peak from an empty stack");
        }
        return data[ptr];
    }
    public void display() throws StackException{
        if (isEmpty()){
            throw new StackException("Stack is empty");
        }
        for (int i = 0; i <= ptr; i++){
            System.out.println(data[i] + " ");
        }
    }
    public boolean isFull(){
        return  ptr==data.length-1;
    }
    private boolean isEmpty(){
        return ptr == -1;
    }
}
