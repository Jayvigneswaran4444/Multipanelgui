package multipanelapp;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MultiPanelSwitch extends JFrame implements ActionListener {

    CardLayout cardLayout;
    JPanel mainPanel;
    JButton nextButton, prevButton;

    public MultiPanelSwitch() {
        setTitle("Multiple Panels Example");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Initialize CardLayout and main panel
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Panel 1
        JPanel panel1 = new JPanel();
        panel1.setBackground(Color.PINK);
        panel1.add(new JLabel("This is Panel 1"));

        // Panel 2
        JPanel panel2 = new JPanel();
        panel2.setBackground(Color.CYAN);
        panel2.add(new JLabel("This is Panel 2"));

        // Panel 3
        JPanel panel3 = new JPanel();
        panel3.setBackground(Color.LIGHT_GRAY);
        panel3.add(new JLabel("This is Panel 3"));

        // Add panels to CardLayout
        mainPanel.add(panel1, "1");
        mainPanel.add(panel2, "2");
        mainPanel.add(panel3, "3");

        // Navigation buttons
        nextButton = new JButton("Next");
        prevButton = new JButton("Previous");

        nextButton.addActionListener(this);
        prevButton.addActionListener(this);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(prevButton);
        buttonPanel.add(nextButton);

        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == nextButton) {
            cardLayout.next(mainPanel);
        } else if (e.getSource() == prevButton) {
            cardLayout.previous(mainPanel);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MultiPanelSwitch frame = new MultiPanelSwitch();
            frame.setVisible(true);
        });
        System.out.println("JAY VIGNESWARAN S A");
        System.out.println("2117240040052");
        }
}