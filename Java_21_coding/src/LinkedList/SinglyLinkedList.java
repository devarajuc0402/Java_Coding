package LinkedList;

public class SinglyLinkedList {

    // Node class
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

    // 1. Display LinkedList
    public void display() {

        Node current = head;

        while (current != null) {

            System.out.print(current.data + " -> ");

            current = current.next;
        }

        System.out.println("null");
    }

    // 2. Insert at beginning
    public void insertAtStart(int data) {

        Node newNode = new Node(data);

        newNode.next = head;

        head = newNode;
    }

    // 3. Insert at end
    public void insertAtEnd(int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;

        while (current.next != null) {

            current = current.next;
        }

        current.next = newNode;
    }

    // 4. Reverse LinkedList
    public void reverse() {

        Node previous = null;

        Node current = head;

        Node next = null;

        while (current != null) {

            next = current.next;

            current.next = previous;

            previous = current;

            current = next;
        }

        head = previous;
    }

    // 5. Search an element
    public boolean search(int target) {

        Node current = head;

        while (current != null) {

            if (current.data == target) {
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // Main method
    public static void main(String[] args) {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);

        System.out.println("Original LinkedList:");
        list.display();

        list.insertAtStart(5);

        System.out.println("After inserting at start:");
        list.display();

        list.insertAtEnd(40);

        System.out.println("After inserting at end:");
        list.display();

        System.out.println("Search 30: " + list.search(30));

        System.out.println("Search 100: " + list.search(100));

        list.reverse();

        System.out.println("After reversing:");
        list.display();
    }
}
