package task3;

public class BoardingRecord {
    // Kept private so other classes cannot change them directly
    private int passengerId;
    private String flightNumber;
    private long requestTime;

    // We use constructor that assign values when creating
    public BoardingRecord(int passengerId, String flightNumber, long requestTime) {
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    // Returns record info
    public int getPassengerId() {
        return passengerId;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public long getRequestTime() {
        return requestTime;
    }

    // Set method modify flight or time details
    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public void setRequestTime(long requestTime) {
        this.requestTime = requestTime;
    }

    // It makes printing a object for easy to read
    @Override
    public String toString() {
        return "BoardingRecord{" +
                "ID=" + passengerId +
                ", Flight='" + flightNumber + '\'' +
                ", Time=" + requestTime +
                '}';
    }
}