package task1;

public class Main {     // the starting point that allows us to run the program
    public static void main(String[] args) {
        System.out.println("TASK 1: PASSENGER LIST (LINKED LIST)");

        PassengerList passengerList = new PassengerList();      // Create an empty list and add 5 sample passengers and their information to it.

        passengerList.addPassenger(new Passenger(101, "Duru Citak", "TK101", "Business", 1));
        passengerList.addPassenger(new Passenger(102, "Feyza Yalcindag", "TK101", "Economy", 3));
        passengerList.addPassenger(new Passenger(103, "Ekin Karaman", "LH402", "First", 1));
        passengerList.addPassenger(new Passenger(104, "Kubra Saglam", "BC485", "Economy", 2));
        passengerList.addPassenger(new Passenger(105, "Bilge Tasci", "LH402", "Business", 2));

        System.out.println("\n Initial Passenger List (5 Passengers) ");
        passengerList.printList();      // We are checking that the passengers are listed.

        int removeId = 103;     // Delete passenger number 103 and then check if it was successful.
        boolean removed = passengerList.removePassenger(removeId);
        if (removed) {
            System.out.println("\nRemoving passenger ID " + removeId + ": Removed successfully.");
        } else {
            System.out.println("\nRemoving passenger ID " + removeId + ": Not found.");
        }

        int searchId = 104;     // Let's check whether the passenger number is on the list or not.
        Passenger found = passengerList.findPassenger(searchId);
        System.out.println("\n Searching for passenger ID " + searchId + ":");
        if (found != null) {
            System.out.println("Found -> " + found);
        } else {
            System.out.println("Passenger not found.");
        }

        System.out.println("\n Final Passenger List ");
        passengerList.printList();      // There should be 4 passengers in the final version.
    }
}