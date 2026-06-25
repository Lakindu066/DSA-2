public class ArrayCircularQueue {

    int[] circularQueue;
    int frontIndex;
    int rearIndex;
    int currentSize;
    int maxCapacity;

    public ArrayCircularQueue(int maxCapacity) {
        this.maxCapacity = maxCapacity;
        circularQueue = new int[maxCapacity];
        frontIndex = 0;
        rearIndex = -1;
        currentSize = 0;
    }

    public void enqueue(int value) {
        if (currentSize == maxCapacity) {
            System.out.println("Full");
            return;
        }

        rearIndex = (rearIndex + 1) % maxCapacity;
        circularQueue[rearIndex] = value;
        currentSize++;
    }

    public int dequeue() {
        if (currentSize == 0) {
            return -1;
        }

        int removedValue = circularQueue[frontIndex];
        frontIndex = (frontIndex + 1) % maxCapacity;
        currentSize--;

        return removedValue;
    }

    public void display() {
        int currentIndex = frontIndex;

        for (int count = 0; count < currentSize; count++) {
            System.out.print(circularQueue[currentIndex] + " ");
            currentIndex = (currentIndex + 1) % maxCapacity;
        }

        System.out.println();
    }

    public static void main(String[] args) {
        ArrayCircularQueue queue = new ArrayCircularQueue(5);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        queue.display();

        queue.dequeue();

        queue.display();
    }
}