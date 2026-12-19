package task1;

public class PassengerList {    // Holds passengers in linked nodes

    private static class Node {     // Each node stores one passenger and points to the next node
        Passenger data;
        Node next;

        Node(Passenger data) {
            this.data = data;
            this.next = null;
        }
    }

    // Head points to the first node, tail points to the last
    private Node head;
    private Node tail;

    public PassengerList() {
        this.head = null;   // Both head and tail are null at the beginning
        this.tail = null;
    }

    // Adds a new passenger to the end of the list
    public void addPassenger(Passenger p) {
        if (p == null) {    // Stop if there is no passenger object
            return;
        }

        Node newNode = new Node(p);

        if (head == null) { // First passenger becomes both head and tail
            head = newNode;
            tail = newNode;
        } else {    // Link new node after current tail and move tail forward
            tail.next = newNode;
            tail = newNode;
        }
    }

    // Finds and removes a passenger by ID and then returns true if deleted
    public boolean removePassenger(int id) {
        if (head == null) { // if the list is empty we can't delete so it will return false
            return false;
        }

        if (head.data.getPassengerId() == id) {     // removing the first passenger
            head = head.next;
            if (head == null) {     // If it was the only node then reset tail too
                tail = null;
            }
            return true;
        }

        // Look one step ahead since we can't go backwards in a singly linked list
        Node current = head;
        while (current.next != null) {
            if (current.next.data.getPassengerId() == id) {
                if (current.next == tail) {     // if we are deleting the last node then update tail
                    tail = current;
                }
                current.next = current.next.next;       // Skip over the deleted node to remove it from the chain
                return true;
            }
            current = current.next;
        }

        return false;       // Reached the end without finding this ID
    }

    // Searches for a passenger by ID starting from head
    public Passenger findPassenger(int id) {
        Node current = head;
        while (current != null) {       // Check each node until a match is found
            if (current.data.getPassengerId() == id) {
                return current.data;
            }
            current = current.next;
        }
        return null;        // Return null when no passenger has that ID
    }

    // Prints all passengers currently stored in the list
    public void printList() {
        if (head == null) {     // Inform user if there are no passengers yet
            System.out.println("Passenger list is empty.");
            return;
        }

        Node current = head;
        while (current != null) {       // Walk through the list and print each passenger
            System.out.println(current.data);
            current = current.next;
        }
    }
}