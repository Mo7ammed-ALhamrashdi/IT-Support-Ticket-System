import java.util.ArrayList;

public class TicketManager {

    private ArrayList<Ticket> tickets = new ArrayList<>();
    private int nextId = 1;

    // Create Ticket
    public void createTicket(String employeeName,
                             String description,
                             String priority) {

        if (employeeName == null || employeeName.isBlank()) {
            System.out.println("Employee name is required.");
            return;
        }

        if (description == null || description.isBlank()) {
            System.out.println("Description is required.");
            return;
        }

        if (priority == null ||
            !priority.trim().matches("(?i)low|medium|high")) {
            System.out.println("Invalid priority.");
            return;
        }

        Ticket ticket = new Ticket(nextId, employeeName,
                description, priority);

        tickets.add(ticket);
        nextId++;

        System.out.println("Ticket created successfully!");
    }

    // View All Tickets
    public int getTotalTickets() {
        return tickets.size();
    }

    public long getOpenTickets() {
        return tickets.stream()
                .filter(t -> "Open".equals(t.getStatus()))
                .count();
    }

    public long getClosedTickets() {
        return tickets.stream()
                .filter(t -> "Closed".equals(t.getStatus()))
                .count();
    }

    public void displayStatistics() {
        System.out.println("Total Tickets: " + getTotalTickets());
        System.out.println("Open Tickets: " + getOpenTickets());
        System.out.println("Closed Tickets: " + getClosedTickets());
    }

    public void viewTickets() {

        if (tickets.isEmpty()) {
            System.out.println("No tickets found.");
            return;
        }

        for (Ticket ticket : tickets) {
            ticket.displayTicket();
        }
    }

    // Search Ticket
    public Ticket searchTicket(int id) {

        for (Ticket ticket : tickets) {
            if (ticket.getTicketId() == id) {
                return ticket;
            }
        }

        return null;
    }

    // Update Ticket
    public void updateTicket(int id, String description,
                             String priority) {

        Ticket ticket = searchTicket(id);

        if (ticket != null) {
            ticket.updateTicket(description, priority);
            System.out.println("Ticket updated successfully!");
        } else {
            System.out.println("Ticket not found.");
        }
    }

    // Close Ticket
    public void closeTicket(int id) {

        Ticket ticket = searchTicket(id);

        if (ticket != null) {
            if ("Closed".equals(ticket.getStatus())) {
                System.out.println("Ticket is already closed.");
                return;
            }

            ticket.closeTicket();
            System.out.println("Ticket closed successfully!");
        } else {
            System.out.println("Ticket not found.");
        }
    }

    // Delete Ticket
    public void deleteTicket(int id) {

        Ticket ticket = searchTicket(id);

        if (ticket != null) {
            tickets.remove(ticket);
            System.out.println("Ticket deleted successfully!");
        } else {
            System.out.println("Ticket not found.");
        }
    }
}