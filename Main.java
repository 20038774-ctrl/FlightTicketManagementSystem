package flightticket;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FlightTicketManagementSystem system = new FlightTicketManagementSystem();

        // Sample flights from Sydney to various destinations
        system.addFlight(new Flight("BG101", "Biman Bangladesh", "Sydney", "Dhaka, Bangladesh", "09:00", "17:30", 50));
        system.addFlight(new Flight("IN205", "Air India", "Sydney", "Delhi, India", "11:00", "19:30", 40));
        system.addFlight(new Flight("NZ309", "Air New Zealand", "Sydney", "Auckland, New Zealand", "08:00", "13:00", 60));
        system.addFlight(new Flight("SG410", "Singapore Airlines", "Sydney", "Singapore", "14:00", "20:00", 55));
        system.addFlight(new Flight("CN512", "Air China", "Sydney", "Beijing, China", "16:00", "23:30", 45));
        system.addFlight(new Flight("MY618", "Malaysia Airlines", "Sydney", "Kuala Lumpur, Malaysia", "10:00", "18:30", 35));
        system.addFlight(new Flight("AE721", "Emirates", "Sydney", "Dubai, UAE", "21:00", "05:00", 30));
        system.addFlight(new Flight("BG133", "US-Bangla", "Sydney", "Chittagong, Bangladesh", "07:30", "16:30", 20));
        system.addFlight(new Flight("IN244", "IndiGo", "Sydney", "Mumbai, India", "13:30", "22:00", 25));
        system.addFlight(new Flight("CN588", "China Eastern", "Sydney", "Shanghai, China", "18:00", "01:30", 38));

        int choice = -1;

        do {
            System.out.println("\n========== Flight Ticket Management System ==========");
            System.out.println("1. Load Passengers from File");
            System.out.println("2. Add Passenger");
            System.out.println("3. View Passenger by ID");
            System.out.println("4. View Passenger by Name");
            System.out.println("5. Update Passenger");
            System.out.println("6. Delete Passenger");
            System.out.println("7. View All Flights");
            System.out.println("8. Add Booking");
            System.out.println("9. View Booking by ID");
            System.out.println("10. Update Booking Status");
            System.out.println("11. Delete Booking");
            System.out.println("12. Run Periodic Evaluation");
            System.out.println("13. Save Passengers to File");
            System.out.println("14. Save Bookings to File");
            System.out.println("15. View All Passengers");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        ArrayList<Passenger> loadedPassengers = FileManager.loadPassengers("flight_passengers_records.csv");
                        system.setPassengers(loadedPassengers);
                        break;

                    case 2:
                        addPassengerMenu(sc, system);
                        break;

                    case 3:
                        System.out.print("Enter Passenger ID: ");
                        system.viewPassengerById(sc.nextLine());
                        break;

                    case 4:
                        System.out.print("Enter Passenger Name: ");
                        system.viewPassengerByName(sc.nextLine());
                        break;

                    case 5:
                        updatePassengerMenu(sc, system);
                        break;

                    case 6:
                        System.out.print("Enter Passenger ID to delete: ");
                        system.deletePassenger(sc.nextLine());
                        break;

                    case 7:
                        system.viewAllFlights();
                        break;

                    case 8:
                        addBookingMenu(sc, system);
                        break;

                    case 9:
                        System.out.print("Enter Booking ID: ");
                        system.viewBookingById(sc.nextLine());
                        break;

                    case 10:
                        System.out.print("Enter Booking ID: ");
                        String bookingId = sc.nextLine();
                        System.out.print("Enter New Booking Status: ");
                        String status = sc.nextLine();
                        system.updateBookingStatus(bookingId, status);
                        break;

                    case 11:
                        System.out.print("Enter Booking ID to delete: ");
                        system.deleteBooking(sc.nextLine());
                        break;

                    case 12:
                        system.runEvaluation();
                        break;

                    case 13:
                        FileManager.savePassengers(system.getPassengers(), "saved_passengers.csv");
                        break;

                    case 14:
                        FileManager.saveBookings(system.getBookings(), "saved_bookings.csv");
                        break;
                    case 15:
                        system.viewAllPassengers();
                        break;
                        
                    case 0:
                        System.out.println("Exiting system...");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }

        } while (choice != 0);

        sc.close();
    }

    private static void addPassengerMenu(Scanner sc, FlightTicketManagementSystem system) {
        System.out.print("Enter Passenger ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Passport Number: ");
        String passport = sc.nextLine();

        Passenger passenger = new Passenger(id, name, email, phone, passport);
        system.addPassenger(passenger);
    }

    private static void updatePassengerMenu(Scanner sc, FlightTicketManagementSystem system) {
        System.out.print("Enter Passenger ID to update: ");
        String id = sc.nextLine();

        System.out.print("Enter New Name: ");
        String newName = sc.nextLine();

        System.out.print("Enter New Email: ");
        String newEmail = sc.nextLine();

        System.out.print("Enter New Phone: ");
        String newPhone = sc.nextLine();

        system.updatePassenger(id, newName, newEmail, newPhone);
    }

    private static void addBookingMenu(Scanner sc, FlightTicketManagementSystem system) {
        System.out.print("Enter Booking ID: ");
        String bookingId = sc.nextLine();

        System.out.print("Enter Passenger ID: ");
        String passengerId = sc.nextLine();

        Passenger passenger = system.findPassengerById(passengerId);
        if (passenger == null) {
            System.out.println("Passenger not found. Load passengers or add one first.");
            return;
        }

        System.out.print("Enter Flight ID: ");
        String flightId = sc.nextLine();

        Flight flight = system.findFlightById(flightId);
        if (flight == null) {
            System.out.println("Flight not found.");
            return;
        }

        if (flight.getAvailableSeats() <= 0) {
            System.out.println("No seats available for this flight.");
            return;
        }

        System.out.print("Enter Ticket ID: ");
        String ticketId = sc.nextLine();

        System.out.print("Enter Seat Number: ");
        String seatNumber = sc.nextLine();

        System.out.print("Enter Class Type (Economy/Business/First): ");
        String classType = sc.nextLine();

        System.out.print("Enter Ticket Price: ");
        double price;
        try {
            price = Double.parseDouble(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid price.");
            return;
        }

        System.out.print("Enter Payment ID: ");
        String paymentId = sc.nextLine();

        System.out.print("Enter Payment Method (Cash/Card): ");
        String paymentMethod = sc.nextLine();

        System.out.print("Enter Payment Status (Paid/Pending/Unpaid): ");
        String paymentStatus = sc.nextLine();

        System.out.print("Enter Booking Status (Confirmed/Waiting/Cancelled): ");
        String bookingStatus = sc.nextLine();

        System.out.print("Enter Booking Date (YYYY-MM-DD): ");
        String bookingDate = sc.nextLine();

        Ticket ticket = new Ticket(ticketId, seatNumber, classType, price, "Confirmed");
        Payment payment = new Payment(paymentId, price, paymentMethod, paymentStatus);

        Booking booking = new Booking(
                bookingId,
                passenger,
                flight,
                ticket,
                payment,
                bookingStatus,
                bookingDate
        );

        system.addBooking(booking);
        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        System.out.println("Remaining seats on flight " + flight.getFlightId() + ": " + flight.getAvailableSeats());
    }
}