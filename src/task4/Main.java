package task4;

import task1.Passenger;
import task2.BoardingRequest;
import task3.BoardingRecord;

public class Main {
    public static void main(String[] args) {
        System.out.println("TASK 4: INTEGRATED AIRPORT SYSTEM");

        AirportSystem system = new AirportSystem();

        // Add some passengers to check list
        System.out.println("\nRegistering passengers:");
        system.addPassenger(new Passenger(101, "Duru Citak", "TK101", "Business", 1));
        system.addPassenger(new Passenger(102, "Feyza Yalcindag", "TK101", "Economy", 3));
        system.addPassenger(new Passenger(103, "Ekin Karaman", "LH402", "First", 1));
        system.addPassenger(new Passenger(104, "Kubra Saglam", "BC485", "Economy", 2));
        system.addPassenger(new Passenger(105, "Bilge Tasci", "LH402", "Business", 2));
        system.addPassenger(new Passenger(106, "Mehmet Kurt", "TK101", "First", 2));
        system.addPassenger(new Passenger(107, "Ayse Beyza Unal", "BC485", "Business", 1));
        system.addPassenger(new Passenger(108, "Efe Tercan", "TK101", "Economy", 1));
        system.addPassenger(new Passenger(109, "Sami Aktaş", "LH402", "First", 1));
        system.addPassenger(new Passenger(110, "Elif Yılmaz", "BC485", "Economy", 2));

        System.out.println("\nTesting duplicate ID:");
        system.addPassenger(new Passenger(101, "Duplicate Test", "TK101", "Economy", 3));

        System.out.println("\nRegistered Passenger List (Insertion Order):");
        system.printPassengers();

        System.out.println("\nSorted Passengers (First -> Business -> Economy, then Group):");
        system.printSortedPassengers();

        // Submit boarding requests
        System.out.println("\nSubmitting boarding requests:");
        system.addBoardingRequest(new BoardingRequest(103, "LH402", 1798110000L));
        system.addBoardingRequest(new BoardingRequest(101, "TK101", 1798110060L));
        system.addBoardingRequest(new BoardingRequest(104, "BC485", 1798110120L));
        system.addBoardingRequest(new BoardingRequest(106, "TK101", 1798110180L));
        system.addBoardingRequest(new BoardingRequest(109, "LH402", 1798110240L));
        system.addBoardingRequest(new BoardingRequest(102, "LH402", 1798110300L));
        system.addBoardingRequest(new BoardingRequest(999, "TK101", 1798110360L));

        System.out.println("\nAdding 2 initial boarding records:");
        system.addBoardingRecord(new BoardingRecord(105, "LH402", 1798109400L));
        system.addBoardingRecord(new BoardingRecord(107, "BC485", 1798109520L));

        System.out.println("\nCurrent Boarding Queue (" + system.getQueueSize() + " Requests):");
        system.printBoardingQueue();

        System.out.println("\nProcessing 4 boarding requests:");
        for (int i = 0; i < 4; i++) {
            BoardingRecord record = system.processBoardingRequest();
            if (record != null) {
                System.out.println("Boarded -> " + record);
            }
        }

        System.out.println("\nRemaining Boarding Queue (" + system.getQueueSize() + " Requests):");
        system.printBoardingQueue();

        // Print completed boardings from most recent to oldest
        System.out.println("\nBoarding History Stack (Top First):");
        system.printBoardingHistory();

        System.out.println("\nFinal System State:");
        system.printSystemState();

        System.out.println("\nUndoing last boarding:");
        BoardingRecord undone = system.undoLastBoarding();
        if (undone != null) {
            System.out.println("Undone -> " + undone);
        }

        System.out.println("\nFinal Boarding History Stack:");
        system.printBoardingHistory();

        // Use peek to verify the latest record
        BoardingRecord latest = system.peekLastBoarding();
        if (latest != null) {
            System.out.println("\nCurrent Top Record (Peek) -> " + latest);
        }
    }
}