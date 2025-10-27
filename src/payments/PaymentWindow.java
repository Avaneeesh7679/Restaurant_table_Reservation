package payments;

import javax.swing.*;
import java.awt.*;

public class PaymentWindow extends JFrame {
    public PaymentWindow() {
        setTitle("Payment Options");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        String[] options = {"UPI", "Net Banking", "Credit/Debit Card", "Cash"};
        JComboBox<String> paymentDropdown = new JComboBox<>(options);
        paymentDropdown.setFont(new Font("Arial", Font.PLAIN, 16));

        JButton payButton = new JButton("Proceed");
        payButton.setFont(new Font("Arial", Font.BOLD, 16));
        payButton.addActionListener(e -> {
            String choice = (String) paymentDropdown.getSelectedItem();
            JOptionPane.showMessageDialog(this, "You selected: " + choice, "Payment Method", JOptionPane.INFORMATION_MESSAGE);
        });

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 1, 20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));
        panel.add(paymentDropdown);
        panel.add(payButton);

        add(panel);
        setVisible(true);
    }
}
