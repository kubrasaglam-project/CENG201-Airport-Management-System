package task4;

import task1.Passenger;
import task1.PassengerList;
import task2.BoardingQueue;
import task2.BoardingRequest;
import task3.BoardingRecord;
import task3.BoardingStack;

//This system class mixed passenger list,queue and stack.
public class AirportSystem {
    // We hold all of them with private.
    private PassengerList passengerList;
    private BoardingQueue boardingQueue;
    private BoardingStack boardingStack;
    private Passenger[] passengerArray;
    private int passengerCount;

    public AirportSystem() {
        this.passengerList = new PassengerList();
        this.boardingQueue = new BoardingQueue();
        this.boardingStack = new BoardingStack();
        this.passengerArray = new Passenger[10];
        this.passengerCount = 0;
    }

    private void expandArray() {
        Passenger[] bigger = new Passenger[passengerArray.length * 2];
        for (int i = 0; i < passengerCount; i++) {
            bigger[i] = passengerArray[i];
        }
        passengerArray = bigger;
    }

    //We should add a new passenger to both the list and the array.
    public boolean addPassenger(Passenger passenger) {
        if (passenger == null) {
            return false;
        }

        if (passengerList.findPassenger(passenger.getPassengerId()) != null) {
            System.out.println("Duplicate ID rejected: Passenger ID " + passenger.getPassengerId() + " already exists.");
            return false;
        }

        passengerList.addPassenger(passenger);

        if (passengerCount == passengerArray.length) {
            expandArray();
        }
        passengerArray[passengerCount] = passenger;
        passengerCount++;
        return true;
    }

    //Deletes passenger by ID if found.
    public boolean removePassenger(int passengerId) {
        boolean removed = passengerList.removePassenger(passengerId);
        if (!removed) {
            return false;
        }

        for (int i = 0; i < passengerCount; i++) {
            if (passengerArray[i].getPassengerId() == passengerId) {
                for (int j = i; j < passengerCount - 1; j++) {
                    passengerArray[j] = passengerArray[j + 1];
                }
                passengerArray[passengerCount - 1] = null;
                passengerCount--;
                break;
            }
        }
        return true;
    }

    //Look at a passenger in passangerList
    public Passenger findPassenger(int passengerId) {
        return passengerList.findPassenger(passengerId);
    }

    //Let's check the passenger and flight then add a request to the queue.
    public boolean addBoardingRequest(BoardingRequest request) {
        if (request == null) {
            return false;
        }
        Passenger passenger = passengerList.findPassenger(request.getPassengerId());
        if (passenger == null) {
            System.out.println("Request rejected: Passenger ID " + request.getPassengerId() + " not found.");
            return false;
        }

        if (request.getFlightNumber() == null ||
                !passenger.getFlightNumber().equalsIgnoreCase(request.getFlightNumber())) {
            System.out.println("Request rejected: Flight mismatch for ID " + request.getPassengerId() +
                    " (expected " + passenger.getFlightNumber() + ").");
            return false;
        }

        boardingQueue.enqueue(request);
        return true;
    }

    public boolean addBoardingRecord(BoardingRecord record) {
        if (record == null) {
            return false;
        }
        boardingStack.push(record);
        return true;
    }

    public BoardingRecord processBoardingRequest() {
        BoardingRequest request = boardingQueue.dequeue();
        if (request == null) {
            System.out.println("No boarding requests waiting in the queue.");
            return null;
        }

        BoardingRecord record = new BoardingRecord(
                request.getPassengerId(),
                request.getFlightNumber(),
                request.getRequestTime()
        );
        boardingStack.push(record);
        return record;
    }

    //It pops and return the most recent boarding record.
    public BoardingRecord undoLastBoarding() {
        BoardingRecord undone = boardingStack.pop();
        if (undone == null) {
            System.out.println("No boarding records to undo.");
            return null;
        }
        return undone;
    }

    //We convert the ticket class into a numerical priority.
    private int getClassPriority(String ticketClass) {
        if (ticketClass == null) {
            return 4;
        }
        if (ticketClass.equalsIgnoreCase("First")) {
            return 1;
        } else if (ticketClass.equalsIgnoreCase("Business")) {
            return 2;
        } else if (ticketClass.equalsIgnoreCase("Economy")) {
            return 3;
        }
        return 4;
    }

    // Comparing the priorities of two passenger.
    private boolean shouldComeBefore(Passenger a, Passenger b) {
        int priorityA = getClassPriority(a.getTicketClass());
        int priorityB = getClassPriority(b.getTicketClass());

        if (priorityA != priorityB) {
            return priorityA < priorityB;
        }
        return a.getBoardingGroup() < b.getBoardingGroup();
    }

    public Passenger[] getSortedPassengersByPriority() {
        Passenger[] sorted = new Passenger[passengerCount];
        for (int i = 0; i < passengerCount; i++) {
            sorted[i] = passengerArray[i];
        }

        for (int i = 1; i < passengerCount; i++) {
            Passenger current = sorted[i];
            int j = i - 1;

            while (j >= 0 && shouldComeBefore(current, sorted[j])) {
                sorted[j + 1] = sorted[j];
                j--;
            }
            sorted[j + 1] = current;
        }

        return sorted;
    }

    public void printPassengers() {
        passengerList.printList();
    }

    // Prints passenger sorted by their ticket class.
    public void printSortedPassengers() {
        if (passengerCount == 0) {
            System.out.println("No passengers registered.");
            return;
        }

        Passenger[] sorted = getSortedPassengersByPriority();
        for (int i = 0; i < sorted.length; i++) {
            System.out.println(sorted[i]);
        }
    }

    public void printBoardingQueue() {
        boardingQueue.printQueue();
    }

    public int getQueueSize() {
        return boardingQueue.size();
    }

    public void printBoardingHistory() {
        boardingStack.printStack();
    }

    public BoardingRecord peekLastBoarding() {
        return boardingStack.peek();
    }

    public void printSystemState() {
        System.out.println("\n Passenger List (Insertion Order) ");
        printPassengers();

        System.out.println("\n Boarding Queue (" + getQueueSize() + " Waiting) ");
        printBoardingQueue();

        System.out.println("\n Boarding History Stack (Top First) ");
        printBoardingHistory();

        System.out.println("\n Sorted Passengers (First -> Business -> Economy, then Group) ");
        printSortedPassengers();
    }
}