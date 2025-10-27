package portfoliomanager;

import javax.swing.*;
import java.awt.*;
import eventdriven.BookingWindow;
import payments.PaymentWindow;

public class MainApp extends JFrame {
    public MainApp() {
        setTitle("Restaurant Management Hub");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 1, 20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));

        JButton bookButton = new JButton("Book a Table");
        JButton payButton = new JButton("Pay Bill Now");

        bookButton.setFont(new Font("Arial", Font.BOLD, 16));
        payButton.setFont(new Font("Arial", Font.BOLD, 16));

        bookButton.addActionListener(e -> new BookingWindow());
        payButton.addActionListener(e -> new PaymentWindow());

        panel.add(bookButton);
        panel.add(payButton);

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MainApp();
    }
}
