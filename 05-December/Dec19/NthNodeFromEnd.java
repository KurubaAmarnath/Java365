
public class NthNodeFromEnd{

    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    Node head;

    void insert(int data){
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

    void findNthFromEnd(int n) {
        Node first = head;
        Node second = head;

        for (int i = 0; i < n; i++) {
            if (first == null) {
                System.out.println("Invalid position");
                return;
            }
            first = first.next;
        }

        while (first != null) {
            first = first.next;
            second = second.next;
        }

        if (second != null) {
            System.out.println(n + "th Node from End: " + second.data);
        } else {
            System.out.println("Invalid position");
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
        NthNodeFromEnd list = new NthNodeFromEnd();

        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);
        list.insert(50);

        System.out.println("Linked List:");
        list.display();

        list.findNthFromEnd(2);
    }
}
