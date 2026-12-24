package task4;

import task1.Passenger;
import task3.BoardingRecord;

public class Main {
    public static void main(String[] args) {
        System.out.println("TASK 4: INTEGRATED AIRPORT SYSTEM");

        AirportSystem system = new AirportSystem();

        // Add some passengers to check list
        System.out.println("\nRegistering passengers:");
        system.registerPassenger(new Passenger(101, "Duru Citak", "TK101", "Business", 1));
        system.registerPassenger(new Passenger(102, "Feyza Yalcindag", "TK101", "Economy", 3));
        system.registerPassenger(new Passenger(103, "Ekin Karaman", "LH402", "First", 1));
        system.registerPassenger(new Passenger(104, "Kubra Saglam", "BC485", "Economy", 2));
        system.registerPassenger(new Passenger(105, "Bilge Tasci", "LH402", "Business", 2));
        system.registerPassenger(new Passenger(106, "Mehmet Kurt", "TK101", "First", 2));
        system.registerPassenger(new Passenger(107, "Ayse Beyza Unal", "BC485", "Business", 1));

        System.out.println("\nTesting duplicate ID:");
        system.registerPassenger(new Passenger(101, "Duplicate Test", "TK101", "Economy", 3));

        System.out.println("\nRegistered Passenger List (Insertion Order):");
        system.printPassengers();

        System.out.println("\nSorted Passengers (First -> Business -> Economy, then Group):");
        system.printSortedPassengers();

        //Submit boarding requests
        System.out.println("\nSubmitting boarding requests:");
        system.submitBoardingRequest(103, "LH402", 1798110000L);
        system.submitBoardingRequest(101, "TK101", 1798110060L);
        system.submitBoardingRequest(104, "BC485", 1798110120L);
        system.submitBoardingRequest(106, "TK101", 1798110180L);
        system.submitBoardingRequest(102, "LH402", 1798110240L);
        system.submitBoardingRequest(999, "TK101", 1798110300L);

        System.out.println("\nCurrent Boarding Queue (" + system.getQueueSize() + " Requests):");
        system.printBoardingQueue();

        System.out.println("\nProcessing 3 boarding requests:");
        for (int i = 0; i < 3; i++) {
            BoardingRecord record = system.processNextBoarding();
            if (record != null) {
                System.out.println("Boarded -> " + record);
            }
        }

        System.out.println("\nRemaining Boarding Queue (" + system.getQueueSize() + " Requests):");
        system.printBoardingQueue();

        // Print completed boardings from most recent to oldest
        System.out.println("\nBoarding History Stack (Top First):");
        system.printBoardingHistory();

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