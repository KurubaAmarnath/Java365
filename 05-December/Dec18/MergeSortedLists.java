
public class MergeSortedLists {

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

    static Node merge(Node first, Node second) {
        Node dummy = new Node(0);
        Node tail = dummy;

        while (first != null && second != null) {

            if (first.data <= second.data) {
                tail.next = first;
                first = first.next;
            } else {
                tail.next = second;
                second = second.next;
            }

            tail = tail.next;
        }

        if (first != null) {
            tail.next = first;
        } else {
            tail.next = second;
        }

        return dummy.next;
    }

    static void display(Node head) {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        MergeSortedLists list1 = new MergeSortedLists();
        MergeSortedLists list2 = new MergeSortedLists();

        list1.insert(10);
        list1.insert(30);
        list1.insert(50);
        list1.insert(70);

        list2.insert(20);
        list2.insert(40);
        list2.insert(60);
        list2.insert(80);

        System.out.println("First List:");
        display(list1.head);

        System.out.println("Second List:");
        display(list2.head);

        Node merged = merge(list1.head, list2.head);

        System.out.println("Merged Sorted List:");
        display(merged);
    }
}