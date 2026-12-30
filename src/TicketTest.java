public class TicketTest {

    public static void main(String[] args) {

        TicketManager manager = new TicketManager();

        manager.createTicket("Ahmed", "Network issue", "High");

        if (manager.getTotalTickets() != 1) {
            throw new AssertionError("Create ticket failed");
        }

        if (manager.searchTicket(1) == null) {
            throw new AssertionError("Search failed");
        }

        manager.closeTicket(1);

        if (manager.getClosedTickets() != 1) {
            throw new AssertionError("Close ticket failed");
        }

        manager.deleteTicket(1);

        if (manager.getTotalTickets() != 0) {
            throw new AssertionError("Delete ticket failed");
        }

        System.out.println("All tests passed.");
    }
}
