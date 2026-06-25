public class DoublyLinkedList {

    class Node {
        int value;
        Node next;
        Node previous;

        Node(int value) {
            this.value = value;
        }
    }

    Node firstNode;

    public void insert(int value) {
        Node newNode = new Node(value);

        if (firstNode == null) {
            firstNode = newNode;
        } else {
            Node currentNode = firstNode;

            while (currentNode.next != null) {
                currentNode = currentNode.next;
            }

            currentNode.next = newNode;
            newNode.previous = currentNode;
        }
    }

    public void display() {
        Node currentNode = firstNode;

        while (currentNode != null) {
            System.out.print(currentNode.value + " ");
            currentNode = currentNode.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();

        list.insert(100);
        list.insert(200);
        list.insert(300);

        list.display();
    }
}