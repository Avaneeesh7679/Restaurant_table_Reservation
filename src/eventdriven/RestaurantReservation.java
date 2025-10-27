package eventdriven;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Calendar;

public class RestaurantReservation extends JFrame implements ActionListener {
    private JPanel mainPanel;
    private JComboBox<String> restaurantDropdown, dayDropdown, monthDropdown, yearDropdown;
    private JButton bookButton, cancelButton, showBookingsButton, paymentButton;
    private JTextField guestsField, timeField;
    private JTextArea outputArea;

    private final String FILE_NAME = "bookings.txt";

    public RestaurantReservation() {
        setTitle("Restaurant Reservation System");
        setSize(650, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("Restaurant Table Reservation", JLabel.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 28));
        titleLabel.setForeground(new Color(50, 50, 120));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 80, 20, 80));

        JLabel selectLabel = new JLabel("Select Restaurant:", JLabel.CENTER);
        selectLabel.setFont(new Font("Arial", Font.BOLD, 16));
        selectLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        String[] restaurants = {
            "Spice Garden", "Ocean View Dine",
            "Urban Tadka", "The Royal Table",
            "Green Leaf Café", "Sunset Bistro"
        };
        restaurantDropdown = new JComboBox<>(restaurants);
        restaurantDropdown.setFont(new Font("Arial", Font.PLAIN, 16));
        restaurantDropdown.setMaximumSize(new Dimension(300, 50));
        restaurantDropdown.setAlignmentX(Component.CENTER_ALIGNMENT);

        showBookingsButton = new JButton("Show Existing Bookings");
        showBookingsButton.setFont(new Font("Arial", Font.BOLD, 14));
        showBookingsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        showBookingsButton.addActionListener(this);

        centerPanel.add(selectLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        centerPanel.add(restaurantDropdown);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        centerPanel.add(showBookingsButton);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Enter Booking Details"));

        formPanel.add(new JLabel("Number of Guests:"));
        guestsField = new JTextField();
        formPanel.add(guestsField);

        formPanel.add(new JLabel("Select Date:"));

        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        String[] days = new String[31];
        for (int i = 1; i <= 31; i++) days[i - 1] = String.valueOf(i);
        dayDropdown = new JComboBox<>(days);

        String[] months = {
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        };
        monthDropdown = new JComboBox<>(months);

        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        String[] years = new String[5];
        for (int i = 0; i < 5; i++) years[i] = String.valueOf(currentYear + i);
        yearDropdown = new JComboBox<>(years);

        JButton yearSelectButton = new JButton("Select Year");
        yearSelectButton.setFont(new Font("Arial", Font.PLAIN, 12));
        yearSelectButton.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(
                    null,
                    "Enter a year (e.g., 2025):",
                    "Year Selection",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (input != null && input.matches("\d{4}")) {
                yearDropdown.removeAllItems();
                yearDropdown.addItem(input);
                yearDropdown.setSelectedItem(input);
            } else if (input != null) {
                JOptionPane.showMessageDialog(null, "Please enter a valid year!", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }
        });

        dayDropdown.setFont(new Font("Arial", Font.PLAIN, 13));
        monthDropdown.setFont(new Font("Arial", Font.PLAIN, 13));
        yearDropdown.setFont(new Font("Arial", Font.PLAIN, 13));

        datePanel.add(dayDropdown);
        datePanel.add(monthDropdown);
        datePanel.add(yearDropdown);
        datePanel.add(yearSelectButton);

        formPanel.add(datePanel);

        formPanel.add(new JLabel("Time (HH:MM):"));
        timeField = new JTextField();
        formPanel.add(timeField);

        bookButton = new JButton("Book Table");
        cancelButton = new JButton("Cancel Booking");
        bookButton.setFont(new Font("Arial", Font.BOLD, 14));
        cancelButton.setFont(new Font("Arial", Font.BOLD, 14));

        bookButton.addActionListener(this);
        cancelButton.addActionListener(this);

        formPanel.add(bookButton);
        formPanel.add(cancelButton);

        paymentButton = new JButton("Payment Options");
        paymentButton.setFont(new Font("Arial", Font.BOLD, 14));
        paymentButton.addActionListener(e -> showPaymentOptions());
        centerPanel.add(paymentButton);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        centerPanel.add(formPanel);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        outputArea = new JTextArea(8, 40);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        outputArea.setBorder(BorderFactory.createTitledBorder("Booking Information"));
        mainPanel.add(new JScrollPane(outputArea), BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private void showPaymentOptions() {
        String[] options = {"UPI", "Net Banking", "Credit/Debit Card", "Cash"};
        String choice = (String) JOptionPane.showInputDialog(
                this,
                "Select Payment Method:",
                "Payment Options",
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]
        );
        if (choice != null) {
            JOptionPane.showMessageDialog(this, "You selected: " + choice, "Payment Method", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        String selectedRestaurant = (String) restaurantDropdown.getSelectedItem();

        switch (command) {
            case "Book Table":
                handleBooking(selectedRestaurant);
                break;
            case "Cancel Booking":
                handleCancellation(selectedRestaurant);
                break;
            case "Show Existing Bookings":
                showExistingBookings(selectedRestaurant);
                break;
        }
    }

    private void handleBooking(String restaurant) {
        String guests = guestsField.getText().trim();
        String day = (String) dayDropdown.getSelectedItem();
        String month = (String) monthDropdown.getSelectedItem();
        String year = (String) yearDropdown.getSelectedItem();
        String time = timeField.getText().trim();

        if (guests.isEmpty() || time.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String date = day + " " + month + " " + year;
        String record = restaurant + "," + guests + "," + date + "," + time;

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(record);
            writer.newLine();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving booking!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        outputArea.setText("✅ Table Booked Successfully!\n\n"
                + "Restaurant: " + restaurant + "\n"
                + "Guests: " + guests + "\n"
                + "Date: " + date + "\n"
                + "Time: " + time);

        JOptionPane.showMessageDialog(this, "Booking saved successfully!");
        clearForm();
    }

    private void handleCancellation(String restaurant) {
        try {
            File inputFile = new File(FILE_NAME);
            File tempFile = new File("temp.txt");

            if (!inputFile.exists()) {
                JOptionPane.showMessageDialog(this, "No bookings found!", "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

            String currentLine;
            boolean found = false;
            while ((currentLine = reader.readLine()) != null) {
                if (currentLine.startsWith(restaurant + ",")) {
                    found = true;
                } else {
                    writer.write(currentLine);
                    writer.newLine();
                }
            }
            writer.close();
            reader.close();

            inputFile.delete();
            tempFile.renameTo(inputFile);

            if (found) {
                outputArea.setText("❌ Booking for " + restaurant + " cancelled.");
                JOptionPane.showMessageDialog(this, "Booking cancelled successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "No booking found for this restaurant!");
            }

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error cancelling booking!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showExistingBookings(String restaurant) {
        outputArea.setText("");
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                outputArea.setText("No bookings file found yet.");
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            StringBuilder bookings = new StringBuilder();

            while ((line = reader.readLine()) != null) {
                if (line.startsWith(restaurant + ",")) {
                    String[] parts = line.split(",");
                    bookings.append("Restaurant: ").append(parts[0])
                            .append("\nGuests: ").append(parts[1])
                            .append("\nDate: ").append(parts[2])
                            .append("\nTime: ").append(parts[3])
                            .append("\n\n");
                }
            }
            reader.close();

            if (bookings.length() > 0)
                outputArea.setText("📘 Existing Bookings for " + restaurant + ":\n\n" + bookings);
            else
                outputArea.setText("No bookings yet for " + restaurant + ".");

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error reading bookings!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        guestsField.setText("");
        timeField.setText("");
    }

    public static void main(String[] args) {
        new RestaurantReservation();
    }
}
