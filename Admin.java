package flightticket;

public class Admin extends User {
    private String role;

    public Admin(String id, String name, String email, String role) {
        super(id, name, email);
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    @Override
    public void displayInfo() {
        System.out.println("Admin ID          : " + id);
        System.out.println("Name              : " + name);
        System.out.println("Email             : " + email);
        System.out.println("Role              : " + role);
    }
}