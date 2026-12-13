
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

    Node head;

    // Insert at beginning
    public void insertAtBeginning(int data) {

        Node newNode = new Node(data);

        newNode.next = head;
        head = newNode;
    }

    // Insert at end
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

    // Delete a node by value
    public void delete(int value) {

        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        if (head.data == value) {
            head = head.next;
            return;
        }

        Node current = head;

        while (current.next != null
                && current.next.data != value) {
            current = current.next;
        }

        if (current.next == null) {
            System.out.println("Element not found.");
            return;
        }

        current.next = current.next.next;
    }

    // Search for an element
    public boolean search(int value) {

        Node current = head;

        while (current != null) {

            if (current.data == value) {
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // Display linked list
    public void display() {

        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    // Count nodes
    public int size() {

        int count = 0;
        Node current = head;

        while (current != null) {
            count++;
            current = current.next;
        }

        return count;
    }

    public static void main(String[] args) {

        SinglyLinkedList list = new SinglyLinkedList();

        // Insert elements
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);

        System.out.println("Original List:");
        list.display();

        // Insert at beginning
        list.insertAtBeginning(5);

        System.out.println("After Insertion at Beginning:");
        list.display();

        // Insert at end
        list.insertAtEnd(40);

        System.out.println("After Insertion at End:");
        list.display();

        // Search
        System.out.println("Search 20: " + list.search(20));

        // Delete
        list.delete(20);

        System.out.println("After Deletion:");
        list.display();

        // Count nodes
        System.out.println("Total Nodes: " + list.size());
    }
}
