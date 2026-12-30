import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        TicketManager manager = new TicketManager();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("    IT SUPPORT TICKET SYSTEM");
            System.out.println("================================");
            System.out.println("1. Create Ticket");
            System.out.println("2. View All Tickets");
            System.out.println("3. Search Ticket");
            System.out.println("4. Update Ticket");
            System.out.println("5. Close Ticket");
            System.out.println("6. Delete Ticket");
            System.out.println("7. Ticket Statistics");
            System.out.println("0. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");
            if (!input.hasNextInt()) {
                System.out.println("Please enter a number.");
                input.nextLine();
                choice = -1;
                continue;
            }

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Employee Name: ");
                    String name = input.nextLine();

                    System.out.print("Issue Description: ");
                    String description = input.nextLine();

                    System.out.print("Priority (Low/Medium/High): ");
                    String priority = input.nextLine();

                    manager.createTicket(name, description, priority);
                    break;

                case 2:
                    manager.viewTickets();
                    break;

                case 3:
                    System.out.print("Enter Ticket ID: ");
                    int searchId = input.nextInt();

                    Ticket ticket = manager.searchTicket(searchId);

                    if (ticket != null) {
                        ticket.displayTicket();
                    } else {
                        System.out.println("Ticket not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Ticket ID: ");
                    int updateId = input.nextInt();
                    input.nextLine();

                    System.out.print("New Description: ");
                    String newDescription = input.nextLine();

                    System.out.print("New Priority: ");
                    String newPriority = input.nextLine();

                    manager.updateTicket(updateId,
                            newDescription, newPriority);
                    break;

                case 5:
                    System.out.print("Enter Ticket ID: ");
                    int closeId = input.nextInt();

                    manager.closeTicket(closeId);
                    break;

                case 6:
                    System.out.print("Enter Ticket ID: ");
                    int deleteId = input.nextInt();

                    manager.deleteTicket(deleteId);
                    break;

                case 7:
                    manager.displayStatistics();
                    break;

                case 0:
                    System.out.println("Thank you for using IT Support System!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        input.close();
    }
}