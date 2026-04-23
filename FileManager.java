package flightticket;

import java.io.*;
import java.util.ArrayList;

public class FileManager {

    public static ArrayList<Passenger> loadPassengers(String fileName) {
        ArrayList<Passenger> passengers = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;

            // Skip CSV header
            reader.readLine();

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");

                if (data.length >= 5) {
                    Passenger passenger = new Passenger(
                            data[0].trim(), // PassengerID
                            data[1].trim(), // Name
                            data[2].trim(), // Email
                            data[3].trim(), // Phone
                            data[4].trim()  // PassportNo
                    );
                    passengers.add(passenger);
                }
            }

            System.out.println("Passengers loaded successfully from file.");

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return passengers;
    }

    public static void savePassengers(ArrayList<Passenger> passengers, String fileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("PassengerID,Name,Email,Phone,PassportNo");

            for (Passenger p : passengers) {
                writer.println(
                        p.getId() + "," +
                        p.getName() + "," +
                        p.getEmail() + "," +
                        p.getPhone() + "," +
                        p.getPassportNumber()
                );
            }

            System.out.println("Passengers saved successfully to file.");

        } catch (IOException e) {
            System.out.println("Error saving passengers: " + e.getMessage());
        }
    }

    public static void saveBookings(ArrayList<Booking> bookings, String fileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("BookingID,PassengerName,FlightID,Origin,Destination,TicketID,Amount,PaymentStatus,BookingStatus,BookingDate");

            for (Booking b : bookings) {
                writer.println(
                        b.getBookingId() + "," +
                        b.getPassenger().getName() + "," +
                        b.getFlight().getFlightId() + "," +
                        b.getFlight().getOrigin() + "," +
                        b.getFlight().getDestination() + "," +
                        b.getTicket().getTicketId() + "," +
                        b.getPayment().getAmount() + "," +
                        b.getPayment().getPaymentStatus() + "," +
                        b.getBookingStatus() + "," +
                        b.getBookingDate()
                );
            }

            System.out.println("Bookings saved successfully to file.");

        } catch (IOException e) {
            System.out.println("Error saving bookings: " + e.getMessage());
        }
    }
}