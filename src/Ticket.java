public class Ticket {

    private final int ticketId;
    private final String employeeName;
    private String description;
    private String priority;
    private String status;

    // Constructor
    public Ticket(int ticketId, String employeeName,
                  String description, String priority) {

        this.ticketId = ticketId;
        this.employeeName = employeeName.trim();
        this.description = description.trim();
        this.priority = priority.trim().toUpperCase(java.util.Locale.ROOT);
        this.status = "Open";
    }

    // Get Ticket ID
    public int getTicketId() {
        return ticketId;
    }

    // Get Status
    public String getStatus() {
        return status;
    }

    // Update Ticket
    public void updateTicket(String description, String priority) {
        this.description = description.trim();
        this.priority = priority.trim().toUpperCase(java.util.Locale.ROOT);
    }

    // Close Ticket
    public void closeTicket() {
        this.status = "Closed";
    }

    // Display Ticket Details
    public void displayTicket() {

        System.out.println("--------------------------");
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Employee: " + employeeName);
        System.out.println("Description: " + description);
        System.out.println("Priority: " + priority);
        System.out.println("Status: " + status);
        System.out.println("--------------------------");
    }
}