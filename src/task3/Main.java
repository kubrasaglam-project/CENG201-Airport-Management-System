package task3;

public class Main {
    public static void main(String[] args) {
        System.out.println("TASK 3: BOARDING RECORD STACK ");

        // Create an empty stack and push 5 records
        BoardingStack boardingStack = new BoardingStack();

        boardingStack.push(new BoardingRecord(101, "TK101", 1798110000L));
        boardingStack.push(new BoardingRecord(102, "TK101", 1798110060L));
        boardingStack.push(new BoardingRecord(103, "LH402", 1798110120L));
        boardingStack.push(new BoardingRecord(104, "BC485", 1798110180L));
        boardingStack.push(new BoardingRecord(105, "LH402", 1798110240L));

        // Let's print starting from top to bottom
        System.out.println("\nInitial Boarding Stack (5 Records, top first):");
        boardingStack.printStack();

        // We use peek to see the top element first
        BoardingRecord latest = boardingStack.peek();
        System.out.println("\nMost recent record (peek):");
        if (latest != null) {
            System.out.println("Peek -> " + latest);
        } else {
            System.out.println("Stack is empty.");
        }

        System.out.println("\nPopping 2 boarding records:");
        for (int i = 0; i < 2; i++) {
            BoardingRecord removed = boardingStack.pop();
            if (removed != null) {
                System.out.println("Popped -> " + removed);
            } else {
                System.out.println("Stack is empty.");
            }
        }

        System.out.println("\nRemaining Boarding Stack (3 Records, top first):");
        boardingStack.printStack();
    }
}