package flightticket;

public class Flight {
    private String flightId;
    private String airline;
    private String origin;
    private String destination;
    private String departureTime;
    private String arrivalTime;
    private int availableSeats;

    public Flight(String flightId, String airline, String origin, String destination,
                  String departureTime, String arrivalTime, int availableSeats) {
        this.flightId = flightId;
        this.airline = airline;
        this.origin = origin;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.availableSeats = availableSeats;
    }

    public String getFlightId() {
        return flightId;
    }

    public String getAirline() {
        return airline;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public void displayFlight() {
        System.out.println("Flight ID         : " + flightId);
        System.out.println("Airline           : " + airline);
        System.out.println("Origin            : " + origin);
        System.out.println("Destination       : " + destination);
        System.out.println("Departure Time    : " + departureTime);
        System.out.println("Arrival Time      : " + arrivalTime);
        System.out.println("Available Seats   : " + availableSeats);
    }
}