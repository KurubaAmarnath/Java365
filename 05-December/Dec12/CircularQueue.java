
import java.util.Scanner;

public class CircularQueue {

    private int[] queue;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public CircularQueue(int capacity) {
        this.capacity = capacity;
        queue = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    // Insert an element
    public void enqueue(int value) {

        if (size == capacity) {
            System.out.println("Queue is Full!");
            return;
        }

        rear = (rear + 1) % capacity;
        queue[rear] = value;
        size++;

        System.out.println(value + " inserted.");
    }

    // Remove an element
    public void dequeue() {

        if (size == 0) {
            System.out.println("Queue is Empty!");
            return;
        }

        System.out.println("Removed: " + queue[front]);

        front = (front + 1) % capacity;
        size--;
    }

    // Display the front element
    public void peek() {

        if (size == 0) {
            System.out.println("Queue is Empty!");
            return;
        }

        System.out.println("Front Element: " + queue[front]);
    }

    // Display queue elements
    public void display() {

        if (size == 0) {
            System.out.println("Queue is Empty!");
            return;
        }

        System.out.print("Queue: ");

        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            System.out.print(queue[index] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter queue capacity: ");
        int capacity = sc.nextInt();

        if (capacity <= 0) {
            System.out.println("Capacity must be positive.");
            sc.close();
            return;
        }

        CircularQueue cq = new CircularQueue(capacity);

        int choice;

        do {
            System.out.println("\n--- Circular Queue Menu ---");
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter value: ");
                    int value = sc.nextInt();
                    cq.enqueue(value);
                    break;

                case 2:
                    cq.dequeue();
                    break;

                case 3:
                    cq.peek();
                    break;

                case 4:
                    cq.display();
                    break;

                case 5:
                    System.out.println("Program terminated.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
