package flightticket;

public class Booking {
    private String bookingId;
    private Passenger passenger;
    private Flight flight;
    private Ticket ticket;
    private Payment payment;
    private String bookingStatus;
    private String bookingDate;

    public Booking(String bookingId, Passenger passenger, Flight flight, Ticket ticket,
                   Payment payment, String bookingStatus, String bookingDate) {
        this.bookingId = bookingId;
        this.passenger = passenger;
        this.flight = flight;
        this.ticket = ticket;
        this.payment = payment;
        this.bookingStatus = bookingStatus;
        this.bookingDate = bookingDate;
    }

    public String getBookingId() {
        return bookingId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public Payment getPayment() {
        return payment;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public void displayBooking() {
        System.out.println("Booking ID        : " + bookingId);
        System.out.println("Passenger         : " + passenger.getName());
        System.out.println("Flight ID         : " + flight.getFlightId());
        System.out.println("Route             : " + flight.getOrigin() + " -> " + flight.getDestination());
        System.out.println("Ticket ID         : " + ticket.getTicketId());
        System.out.println("Booking Status    : " + bookingStatus);
        System.out.println("Booking Date      : " + bookingDate);
        System.out.println("Payment Status    : " + payment.getPaymentStatus());
        System.out.println("Amount            : $" + payment.getAmount());
    }

    public void applyReward() {
        if (passenger.getTotalBookings() >= 3 && ticket.getPrice() >= 30) {
            ticket.setPrice(ticket.getPrice() - 30);
            System.out.println("Reward applied to booking " + bookingId + ": $30 loyalty discount.");
        }
    }

    public void applyPenalty() {
        if (payment.getPaymentStatus().equalsIgnoreCase("Pending")
                || payment.getPaymentStatus().equalsIgnoreCase("Unpaid")) {
            payment.setAmount(payment.getAmount() + 50);
            System.out.println("Penalty applied to booking " + bookingId + ": $50 late payment charge.");
        }
    }
}