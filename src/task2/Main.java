package task2;

public class Main {
    public static void main(String[] args) {
        System.out.println("TASK 2: BOARDING QUEUE (FIFO)");

        // We create an empty queue and add 8 sample boarding requests
        BoardingQueue boardingQueue = new BoardingQueue();

        boardingQueue.enqueue(new BoardingRequest(101, "TK101", 1798110000L));
        boardingQueue.enqueue(new BoardingRequest(102, "TK101", 1798110060L));
        boardingQueue.enqueue(new BoardingRequest(103, "LH402", 1798110120L));
        boardingQueue.enqueue(new BoardingRequest(104, "BC485", 1798110180L));
        boardingQueue.enqueue(new BoardingRequest(105, "LH402", 1798110240L));
        boardingQueue.enqueue(new BoardingRequest(106, "TK101", 1798110300L));
        boardingQueue.enqueue(new BoardingRequest(107, "BC485", 1798110360L));
        boardingQueue.enqueue(new BoardingRequest(108, "LH402", 1798110420L));

        // Print the starting queue and its lenght
        System.out.println("\nInitial Boarding Queue (" + boardingQueue.size() + " Requests):");
        boardingQueue.printQueue();

        System.out.println("\nProcessing 3 boarding requests:");
        for (int i = 0; i < 3; i++) {
            BoardingRequest processed = boardingQueue.dequeue();
            if (processed != null) {
                System.out.println("Dequeued -> " + processed);
            } else {
                System.out.println("Queue is empty.");
            }
        }

        System.out.println("\nRemaining Boarding Queue (" + boardingQueue.size() + " Requests):");
        boardingQueue.printQueue();
    }
}