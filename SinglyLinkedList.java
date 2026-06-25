public class SinglyLinkedList {

    class Node {
        int value;
        Node next;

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
        SinglyLinkedList list = new SinglyLinkedList();

        list.insert(5);
        list.insert(10);
        list.insert(15);

        list.display();
    }
}