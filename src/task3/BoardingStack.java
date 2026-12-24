package task3;

public class BoardingStack {

    private static class Node {
        BoardingRecord data;
        Node next;

        Node(BoardingRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    // Keeps track of the top element in the stack
    private Node top;

    public BoardingStack() { // Starts with an empty stack
        this.top = null;
    }

    // Adds a new record to the top of the stack
    public void push(BoardingRecord record) {
        if (record == null) {
            return;
        }

        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
    }

    // Pop removes and returns the top record
    public BoardingRecord pop() {
        if (top == null) {
            return null;
        }

        BoardingRecord removed = top.data;
        top = top.next;
        return removed;
    }

    // Peek returns the top record without removing it
    public BoardingRecord peek() {
        if (top == null) {
            return null;
        }
        return top.data;
    }

    public void printStack() {
        if (top == null) {
            System.out.println("Boarding stack is empty.");
            return;
        }

        Node current = top;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}