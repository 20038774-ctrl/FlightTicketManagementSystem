package flightticket;

public class Passenger extends User {
    private String phone;
    private String passportNumber;
    private int totalBookings;

    public Passenger(String id, String name, String email, String phone, String passportNumber) {
        super(id, name, email);
        this.phone = phone;
        this.passportNumber = passportNumber;
        this.totalBookings = 0;
    }

    public String getPhone() {
        return phone;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    public int getTotalBookings() {
        return totalBookings;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber;
    }

    public void incrementBookings() {
        totalBookings++;
    }

    public void setTotalBookings(int totalBookings) {
        this.totalBookings = totalBookings;
    }

    @Override
    public void displayInfo() {
        System.out.printf("%-6s %-20s %-25s %-15s %-10s%n",
            id, name, email, phone, passportNumber);
    }
}