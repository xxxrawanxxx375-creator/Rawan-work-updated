/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */package projectgroupd;

import javax.swing.*;
import java.awt.*;

public class CostumerPage {

    private JLabel createTitle() {
        JLabel title = new JLabel("Event Ticket Booking System", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(70, 0, 120)); 
        return title;
    }

    public void openPage() {

        try {
            UIManager.setLookAndFeel(
                    "javax.swing.plaf.nimbus.NimbusLookAndFeel"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }

        UIManager.put("nimbusBase", new Color(210, 180, 255));
        UIManager.put("nimbusFocus", new Color(210, 180, 255));
        UIManager.put("control", new Color(245, 240, 255));

        String name = "";
        String phone = "";

        while (true) {

            JLabel title = createTitle();

            JLabel welcome = new JLabel(
                    "Welcome! Please login to proceed.",
                    SwingConstants.CENTER
            );
            welcome.setForeground(new Color(140, 0, 200)); 

            JTextField nameField = new JTextField();
            JTextField phoneField = new JTextField();

            JPanel panel = new JPanel();
            panel.setLayout(new GridLayout(0, 1, 5, 5));

            panel.add(title);
            panel.add(welcome);
            panel.add(new JLabel("Name:"));
            panel.add(nameField);
            panel.add(new JLabel("Phone:"));
            panel.add(phoneField);

            int costumerOption = JOptionPane.showConfirmDialog(
                    null,
                    panel,
                    "Costumer Information",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (costumerOption != JOptionPane.OK_OPTION) {
                return;
            }

            name = nameField.getText();
            phone = phoneField.getText();

            try {
                Costumer c = new Costumer();
                c.setName(name);
                c.setPhone(phone);
                break;

            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(
                        null,
                        e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }

        int confirm = JOptionPane.showConfirmDialog(
                null,
                "Confirm payment?",
                "Payment",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (confirm != JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(
                    null,
                    "Payment cancelled.",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        String holder = "";
        String cardId = "";
        String cvv = "";
        String date = "";

        while (true) {

            JLabel title = createTitle();

            JTextField holderField = new JTextField();
            JTextField cardIdField = new JTextField();
            JTextField cvvField = new JTextField();
            JTextField dateField = new JTextField();

            JPanel panel = new JPanel();
            panel.setLayout(new GridLayout(0, 1, 5, 5));

            panel.add(title);
            panel.add(new JLabel("Card Holder:"));
            panel.add(holderField);
            panel.add(new JLabel("Card ID:"));
            panel.add(cardIdField);
            panel.add(new JLabel("CVV:"));
            panel.add(cvvField);
            panel.add(new JLabel("Expiry Date:"));
            panel.add(dateField);

            int paymentOption = JOptionPane.showConfirmDialog(
                    null,
                    panel,
                    "Payment Information",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (paymentOption != JOptionPane.OK_OPTION) {
                return;
            }

            holder = holderField.getText();
            cardId = cardIdField.getText();
            cvv = cvvField.getText();
            date = dateField.getText();

            try {
                Payment p = new Payment();
                p.setCardHolder(holder);
                p.setCardId(cardId);
                p.setCVV(cvv);
                p.setExDate(date);
                break;

            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(
                        null,
                        e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }

        Payment payment = new Payment(cardId, holder, cvv, date);
        Costumer customer = new Costumer(name, phone, payment);

        FileManager.saveCustomer(customer);

        JOptionPane.showMessageDialog(
                null,
                "Payment completed successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}