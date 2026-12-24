package task2;

public class BoardingRequest {  // This holds the information for one boarding request
    // We use private so other classes cannot change them
    private int passengerId;
    private String flightNumber;
    private long requestTime;


    public BoardingRequest(int passengerId, String flightNumber, long requestTime) {
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    // Returns request details
    public int getPassengerId() {
        return passengerId;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public long getRequestTime() {
        return requestTime;
    }

    // We use setters in here to allow updating flight number and request time
    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public void setRequestTime(long requestTime) {
        this.requestTime = requestTime;
    }

    // This format request info for readable output
    @Override
    public String toString() {
        return "BoardingRequest{" +
                "ID=" + passengerId +
                ", Flight='" + flightNumber + '\'' +
                ", Time=" + requestTime +
                '}';
    }
}