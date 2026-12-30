import javax.swing.*;
import java.awt.*;

public class TicketGUI extends JFrame {

    private final TicketManager manager = new TicketManager();

    private final JLabel totalLabel = new JLabel("0");
    private final JLabel openLabel = new JLabel("0");
    private final JLabel closedLabel = new JLabel("0");

    public TicketGUI() {

        setTitle("IT Support Ticket System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JLabel header = new JLabel(
            "  IT SUPPORT | Help Desk"
        );

        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setForeground(Color.WHITE);
        header.setBackground(new Color(24, 50, 75));
        header.setOpaque(true);
        header.setPreferredSize(new Dimension(1000, 65));

        add(header, BorderLayout.NORTH);

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(35, 63, 89));
        sidebar.setPreferredSize(new Dimension(200, 600));
        sidebar.setLayout(new GridLayout(7, 1, 5, 10));
        sidebar.setBorder(
            BorderFactory.createEmptyBorder(20, 10, 20, 10)
        );

        JButton dashboard = new JButton("Dashboard");
        JButton newTicket = new JButton("New Ticket");
        JButton allTickets = new JButton("All Tickets");
        JButton search = new JButton("Search Ticket");
        JButton close = new JButton("Close Ticket");
        JButton delete = new JButton("Delete Ticket");
        JButton exit = new JButton("Exit");

        sidebar.add(dashboard);
        sidebar.add(newTicket);
        sidebar.add(allTickets);
        sidebar.add(search);
        sidebar.add(close);
        sidebar.add(delete);
        sidebar.add(exit);

        add(sidebar, BorderLayout.WEST);

        // Main Dashboard
        JPanel content = new JPanel(new BorderLayout(15, 15));
        content.setBackground(new Color(242, 245, 249));
        content.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 28));

        content.add(title, BorderLayout.NORTH);

        // Statistics Cards
        JPanel statistics = new JPanel(new GridLayout(1, 3, 15, 15));
        statistics.setOpaque(false);

        statistics.add(createCard(
            "Total Tickets", totalLabel,
            new Color(37, 99, 235)
        ));

        statistics.add(createCard(
            "Open Tickets", openLabel,
            new Color(217, 119, 6)
        ));

        statistics.add(createCard(
            "Closed Tickets", closedLabel,
            new Color(21, 128, 61)
        ));

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.add(statistics, BorderLayout.NORTH);

        content.add(center, BorderLayout.CENTER);

        JLabel welcome = new JLabel(
            "Welcome to the IT Support Management System"
        );

        content.add(welcome, BorderLayout.SOUTH);

        add(content, BorderLayout.CENTER);

        // Button Actions
        dashboard.addActionListener(e -> refreshStatistics());

        newTicket.addActionListener(e -> createTicket());

        exit.addActionListener(e -> dispose());

        JButton[] pendingButtons = {
            allTickets, search, close, delete
        };

        for (JButton button : pendingButtons) {
            button.setEnabled(false);
        }

        refreshStatistics();
    }

    private JPanel createCard(String title,
                              JLabel value,
                              Color color) {

        JPanel card = new JPanel(new GridLayout(2, 1));
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(180, 120));

        card.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel label = new JLabel(title);
        label.setFont(new Font("Arial", Font.PLAIN, 16));

        value.setFont(new Font("Arial", Font.BOLD, 36));
        value.setForeground(color);

        card.add(label);
        card.add(value);

        return card;
    }

    private void createTicket() {

        JTextField name = new JTextField();
        JTextField description = new JTextField();

        JComboBox<String> priority = new JComboBox<>(
            new String[]{"Low", "Medium", "High"}
        );

        Object[] fields = {
            "Employee Name:", name,
            "Issue Description:", description,
            "Priority:", priority
        };

        int result = JOptionPane.showConfirmDialog(
            this,
            fields,
            "Create New Ticket",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            if (name.getText().isBlank() ||
                description.getText().isBlank()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please complete all fields."
                );

                return;
            }

            manager.createTicket(
                name.getText(),
                description.getText(),
                (String) priority.getSelectedItem()
            );

            refreshStatistics();

            JOptionPane.showMessageDialog(
                this,
                "Ticket created successfully!"
            );
        }
    }

    private void refreshStatistics() {

        totalLabel.setText(
            String.valueOf(manager.getTotalTickets())
        );

        openLabel.setText(
            String.valueOf(manager.getOpenTickets())
        );

        closedLabel.setText(
            String.valueOf(manager.getClosedTickets())
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new TicketGUI().setVisible(true);
        });
    }
}
