package flightticket;

public class Ticket {
    private String ticketId;
    private String seatNumber;
    private String classType;
    private double price;
    private String status;

    public Ticket(String ticketId, String seatNumber, String classType, double price, String status) {
        this.ticketId = ticketId;
        this.seatNumber = seatNumber;
        this.classType = classType;
        this.price = price;
        this.status = status;
    }

    public String getTicketId() {
        return ticketId;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public String getClassType() {
        return classType;
    }

    public double getPrice() {
        return price;
    }

    public String getStatus() {
        return status;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public void setClassType(String classType) {
        this.classType = classType;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayTicket() {
        System.out.println("Ticket ID         : " + ticketId);
        System.out.println("Seat Number       : " + seatNumber);
        System.out.println("Class Type        : " + classType);
        System.out.println("Price             : $" + price);
        System.out.println("Status            : " + status);
    }
}