package flightticket;

import java.util.ArrayList;

public class FlightTicketManagementSystem {
    private ArrayList<Passenger> passengers;
    private ArrayList<Flight> flights;
    private ArrayList<Booking> bookings;

    public FlightTicketManagementSystem() {
        passengers = new ArrayList<>();
        flights = new ArrayList<>();
        bookings = new ArrayList<>();
    }

    public void addPassenger(Passenger passenger) {
        passengers.add(passenger);
        System.out.println("Passenger added successfully.");
    }

    public void viewPassengerById(String id) {
        Passenger passenger = findPassengerById(id);
        if (passenger != null) {
            passenger.displayInfo();
        } else {
            System.out.println("Passenger not found.");
        }
    }

    public void viewPassengerByName(String name) {
        boolean found = false;
        for (Passenger p : passengers) {
            if (p.getName().equalsIgnoreCase(name)) {
                p.displayInfo();
                System.out.println("-------------------------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No passenger found with that name.");
        }
    }

    public void updatePassenger(String id, String newName, String newEmail, String newPhone) {
        Passenger passenger = findPassengerById(id);
        if (passenger != null) {
            passenger.setName(newName);
            passenger.setEmail(newEmail);
            passenger.setPhone(newPhone);
            System.out.println("Passenger updated successfully.");
        } else {
            System.out.println("Passenger not found.");
        }
    }

    public void deletePassenger(String id) {
        Passenger passenger = findPassengerById(id);
        if (passenger != null) {
            passengers.remove(passenger);
            System.out.println("Passenger deleted successfully.");
        } else {
            System.out.println("Passenger not found.");
        }
    }

    public Passenger findPassengerById(String passengerId) {
        for (Passenger p : passengers) {
            if (p.getId().equalsIgnoreCase(passengerId)) {
                return p;
            }
        }
        return null;
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public Flight findFlightById(String flightId) {
        for (Flight f : flights) {
            if (f.getFlightId().equalsIgnoreCase(flightId)) {
                return f;
            }
        }
        return null;
    }

    public void viewAllFlights() {
        if (flights.isEmpty()) {
            System.out.println("No flights available.");
            return;
        }

        for (Flight flight : flights) {
            flight.displayFlight();
            System.out.println("-------------------------------------");
        }
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.getPassenger().incrementBookings();
        System.out.println("Booking added successfully.");
    }

    public void viewBookingById(String bookingId) {
        Booking booking = findBookingById(bookingId);
        if (booking != null) {
            booking.displayBooking();
        } else {
            System.out.println("Booking not found.");
        }
    }

    public Booking findBookingById(String bookingId) {
        for (Booking b : bookings) {
            if (b.getBookingId().equalsIgnoreCase(bookingId)) {
                return b;
            }
        }
        return null;
    }

    public void deleteBooking(String bookingId) {
        Booking booking = findBookingById(bookingId);
        if (booking != null) {
            bookings.remove(booking);
            System.out.println("Booking deleted successfully.");
        } else {
            System.out.println("Booking not found.");
        }
    }

    public void updateBookingStatus(String bookingId, String status) {
        Booking booking = findBookingById(bookingId);
        if (booking != null) {
            booking.setBookingStatus(status);
            System.out.println("Booking status updated successfully.");
        } else {
            System.out.println("Booking not found.");
        }
    }

    public void runEvaluation() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings available for evaluation.");
            return;
        }

        for (Booking booking : bookings) {
            booking.applyReward();
            booking.applyPenalty();
        }
        System.out.println("Periodic evaluation completed.");
    }
    public void viewAllPassengers() {
        if (passengers.isEmpty()) {
            System.out.println("No passengers available.");
            return;
        }
        System.out.printf("%-6s %-20s %-25s %-15s %-10s%n",
        	    "ID", "Name", "Email", "Phone", "Passport");
        	System.out.println("--------------------------------------------------------------");
        	
        for (Passenger p : passengers) {
            p.displayInfo();
            System.out.println("-----------------------------------");
        }
    }

    public ArrayList<Passenger> getPassengers() {
        return passengers;
    }

    public ArrayList<Flight> getFlights() {
        return flights;
    }

    public ArrayList<Booking> getBookings() {
        return bookings;
    }

    public void setPassengers(ArrayList<Passenger> passengers) {
        this.passengers = passengers;
    }

    public void setFlights(ArrayList<Flight> flights) {
        this.flights = flights;
    }

    public void setBookings(ArrayList<Booking> bookings) {
        this.bookings = bookings;
    }
}