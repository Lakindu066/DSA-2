import java.util.LinkedList;
import java.util.Queue;

public class StackQueueDequeueFriendly {

    Queue<Integer> mainQueue = new LinkedList<>();
    Queue<Integer> tempQueue = new LinkedList<>();

    public void push(int value) {
        mainQueue.add(value);
    }

    public int pop() {
        if (mainQueue.isEmpty()) {
            return -1;
        }

        while (mainQueue.size() > 1) {
            tempQueue.add(mainQueue.remove());
        }

        int removedValue = mainQueue.remove();

        Queue<Integer> swapQueue = mainQueue;
        mainQueue = tempQueue;
        tempQueue = swapQueue;

        return removedValue;
    }

    public static void main(String[] args) {
        StackQueueDequeueFriendly stack = new StackQueueDequeueFriendly();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Pop: " + stack.pop());
        System.out.println("Pop: " + stack.pop());
    }
}