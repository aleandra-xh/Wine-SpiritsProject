package projekti_final_dominusoft;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;



public class CardPage extends JFrame {

    public CardPage() {
        Color backgroundColor = new Color(0xF9F6F3);
        Color textColor = new Color(0x4E342E);
        Color buttonColor = new Color(0xA67C52);
        Color borderColor = new Color(0xD7CCC8);

        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        setSize(screenSize.width, screenSize.height);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(backgroundColor);
        headerPanel.setPreferredSize(new Dimension(screenSize.width, 70));
        headerPanel.setBorder(new EmptyBorder(10, 30, 10, 30));

        JLabel title = new JLabel("Karta Juaj", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 30));
        title.setForeground(textColor);
        headerPanel.add(title, BorderLayout.CENTER);

        JButton backButton = createStyledButton("Kthehu te produktet", buttonColor);
        backButton.addActionListener(e -> {
            dispose();
            new CustomerPage();
        });
        headerPanel.add(backButton, BorderLayout.WEST);

        add(headerPanel, BorderLayout.NORTH);

        JPanel productPanel = new JPanel();
        productPanel.setLayout(new BoxLayout(productPanel, BoxLayout.Y_AXIS));
        productPanel.setBackground(backgroundColor);

        JScrollPane scrollPane = new JScrollPane(productPanel);
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBorder(null);
        add(scrollPane, BorderLayout.CENTER);

        Card cart = Card.getInstance();
        ArrayList<Product> products = cart.getProducts();

        for (Product p : products) {
            JPanel panel = new JPanel(null);
            panel.setPreferredSize(new Dimension(screenSize.width -100 , 200));
            panel.setMaximumSize(new Dimension(screenSize.width -100, 200));
            panel.setBackground(Color.WHITE);
            panel.setBorder(new LineBorder(borderColor, 1, true));

            JLabel imageLabel = new JLabel();
            ImageIcon icon = new ImageIcon(p.getImagePath());
            Image image = icon.getImage().getScaledInstance(100, 130, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(image));
            imageLabel.setBounds(20, 35, 100, 130);
            panel.add(imageLabel);

            JLabel infoLabel = new JLabel("<html><b>Emri:</b> " + p.getemri() +
                    "<br><b>Çmimi:</b> " + p.getCmimi() + " €</html>");
            infoLabel.setBounds(140, 40, screenSize.width - 300, 90);
            infoLabel.setFont(new Font("Serif", Font.PLAIN, 18));
            infoLabel.setForeground(textColor);
            panel.add(infoLabel);

            productPanel.add(panel);
            productPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        }

        double total = 0;
        for (Product p : products) {
            total += p.getCmimi();
        }

        JLabel totalLabel = new JLabel("Totali: " + String.format("%.2f", total) + " €");
        totalLabel.setFont(new Font("Serif", Font.BOLD, 22));
        totalLabel.setForeground(textColor);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setPreferredSize(new Dimension(screenSize.width, 100));
        bottomPanel.setBackground(backgroundColor);
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 50, 30));

        JButton confirmButton = createStyledButton("Konfirmo porosinë", buttonColor);
        confirmButton.addActionListener((ActionEvent e) -> {
            JOptionPane.showMessageDialog(this, "Porosia u krye me sukses! Faleminderit.");
            cart.clearCart();
            dispose();
            new CardPage();
        });

        JButton removeAllButton = createStyledButton("Pastro", buttonColor);
        removeAllButton.addActionListener((ActionEvent e) -> {
            cart.clearCart();
            dispose();
            new CardPage();
        });

        bottomPanel.add(totalLabel);
        bottomPanel.add(confirmButton);
        bottomPanel.add(removeAllButton);

        add(bottomPanel, BorderLayout.SOUTH);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);

    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Serif", Font.PLAIN, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusable(false);
        return button;
    }

   
}
