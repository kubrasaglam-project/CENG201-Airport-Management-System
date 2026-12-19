package task1;

// This class represents a single passenger and their flight information
public class Passenger {
    private int passengerId; // We made them private so that classes cannot modify them directly.
    private String name;
    private String flightNumber;
    private String ticketClass;
    private int boardingGroup;

    // We use constructor to fill in passenger details
    public Passenger(int passengerId, String name, String flightNumber, String ticketClass, int boardingGroup) {

        this.passengerId = passengerId;
        this.name = name;
        this.flightNumber = flightNumber;
        this.ticketClass = ticketClass;
        this.boardingGroup = boardingGroup;
    }

    // Getters for reading fields and passengerId has no setter method so it stays unique
    public int getPassengerId() {
        return passengerId;
    }

    public String getName() {
        return name;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getTicketClass() {
        return ticketClass;
    }

    public int getBoardingGroup() {
        return boardingGroup;
    }

    // Setters allow updating details. So we can change these later.
    public void setName(String name) {
        this.name = name;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public void setTicketClass(String ticketClass) {
        this.ticketClass = ticketClass;
    }

    public void setBoardingGroup(int boardingGroup) {
        this.boardingGroup = boardingGroup;
    }

    // Makes printing a passenger object readable
    @Override
    public String toString() {
        return "Passenger{" +
                "ID=" + passengerId +
                ", Name='" + name + '\'' +
                ", Flight='" + flightNumber + '\'' +
                ", Class='" + ticketClass + '\'' +
                ", Group=" + boardingGroup +
                '}';
    }
}