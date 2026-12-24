package task2;

public class BoardingQueue {

    // Each node holds one request
    private static class Node {
        BoardingRequest data;
        Node next;

        Node(BoardingRequest data) {
            this.data = data;
            this.next = null;
        }
    }

    // front is the first request, rear is the last and size tracks the count
    private Node front;
    private Node rear;
    private int size;

    public BoardingQueue() {  // We should start with an empty queue and size 0
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    // Let's add a new boarding request to the back of the queue
    public void enqueue(BoardingRequest request) {
        if (request == null) {
            return;
        }

        Node newNode = new Node(request);

        if (rear == null) { // If queue is empty, first node becomes both front and rear
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    public BoardingRequest dequeue() {
        if (front == null) {    // Return null if there are no requests to remove
            return null;
        }

        BoardingRequest removed = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        size--;
        return removed;
    }

    // It gives the current number of items in the queue
    public int size() {
        return size;
    }

    public void printQueue() { // In there print all waiting requests from front to rear
        if (front == null) {
            System.out.println("Boarding queue is empty.");
            return;
        }

        Node current = front;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}