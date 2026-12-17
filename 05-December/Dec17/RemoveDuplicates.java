
public class RemoveDuplicates {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    Node head;

    void insert(int data) {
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

    void removeDuplicates() {
        Node current = head;

        while (current != null && current.next != null) {
            if (current.data == current.next.data) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
    }

    void display() {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        RemoveDuplicates list = new RemoveDuplicates();

        list.insert(10);
        list.insert(10);
        list.insert(20);
        list.insert(20);
        list.insert(30);
        list.insert(40);
        list.insert(40);

        System.out.println("Original List:");
        list.display();

        list.removeDuplicates();

        System.out.println("After Removing Duplicates:");
        list.display();
    }
}
