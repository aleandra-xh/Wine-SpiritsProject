
package projekti_final_dominusoft;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerPage extends JFrame {

    Color backgroundColor = new Color(0xF9F6F3);
    Color textColor = new Color(0x4E342E);
    Color buttonColor = new Color(0xA67C52);
    Color borderColor = new Color(0xD7CCC8);

    public CustomerPage() {
        setTitle("Wine & Spirits");

        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        int width = screenSize.width;
        int height = screenSize.height;
        setSize(width, height);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(backgroundColor);

        JLabel titleLabel = new JLabel("Wine & Spirits");
        titleLabel.setFont(new Font("Serif", Font.BOLD, 40));
        titleLabel.setForeground(textColor);
        titleLabel.setBounds((int)(width * 0.4), 20, 400, 50);
        add(titleLabel);

        JButton dilButton = createStyledButton("Dil", buttonColor);
        dilButton.setBounds(width - 140, 20, 100, 30);
        dilButton.addActionListener(e -> {
            dispose();
            new LogInPage();
        });
        add(dilButton);

        JButton cartButton = createStyledButton("Karta juaj", buttonColor);
        cartButton.setBounds(20, 20, 150, 30);
        cartButton.setFont(new Font("Serif", Font.BOLD, 16));
        cartButton.addActionListener(e -> {
            dispose();
            new CardPage();
        });
        add(cartButton);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 100, width - 60, height - 160);
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBorder(null);

        JPanel productPanel = new JPanel();
        productPanel.setLayout(null);
        productPanel.setBackground(backgroundColor);
        scrollPane.setViewportView(productPanel);
        add(scrollPane);

        displayProducts(productPanel);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
   
    }

    private void displayProducts(JPanel container) {
        try (Connection conn = DataBaseConnection.getConnection()) {
            String query = "SELECT * FROM products";
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            int spacing = 20;
            int itemsPerRow = 4;

            int containerWidth = container.getWidth();
            if (containerWidth == 0) {
                containerWidth = this.getWidth() - 60;
            }

            int panelWidth = (containerWidth - (spacing * (itemsPerRow - 1))) / itemsPerRow;
            int panelHeight = 330;

            int x = 0;
            int y = 20;
            int count = 0;

            while (rs.next()) {
                JPanel panel = new JPanel(null);
                panel.setBounds(x, y, panelWidth, panelHeight);
                panel.setBorder(BorderFactory.createLineBorder(borderColor, 1, true));
                panel.setBackground(Color.WHITE);

                String imageName = rs.getString("Image_path");
                ImageIcon icon = new ImageIcon(imageName);
                int imgWidth = 160;
                int imgHeight = 250;
                Image image = icon.getImage().getScaledInstance(imgWidth, imgHeight, Image.SCALE_SMOOTH);
                JLabel imageLabel = new JLabel(new ImageIcon(image));
                imageLabel.setBounds(10, 10, imgWidth, imgHeight);
                panel.add(imageLabel);

                Product product = new Product(
                    rs.getInt("ID"),
                    rs.getString("Emri"),
                    rs.getString("Vendi Prodhimit"),
                    rs.getString("Kategoria"),
                    rs.getInt("Viti Prodhimit"),
                    rs.getDouble("Cmimi"),
                    rs.getString("Image_path")
                );

                int labelX = 200;
                int labelY = 10;
                int labelHeight = 30;
                int labelWidth = panelWidth - labelX - 15;

                JLabel nameLabel = new JLabel("Emri: " + product.getemri());
                nameLabel.setBounds(labelX, labelY, labelWidth, labelHeight);
                nameLabel.setForeground(textColor);
                nameLabel.setFont(new Font("Serif", Font.BOLD, 16));
                panel.add(nameLabel);
                labelY += labelHeight + 5;

                JLabel placeLabel = new JLabel("Vendi: " + product.getVendiProdhimit());
                placeLabel.setBounds(labelX, labelY, labelWidth, labelHeight);
                placeLabel.setForeground(textColor);
                placeLabel.setFont(new Font("Serif", Font.PLAIN, 15));
                panel.add(placeLabel);
                labelY += labelHeight + 5;

                JLabel categoryLabel = new JLabel("Kategoria: " + product.getKategoria());
                categoryLabel.setBounds(labelX, labelY, labelWidth, labelHeight);
                categoryLabel.setForeground(textColor);
                categoryLabel.setFont(new Font("Serif", Font.PLAIN, 15));
                panel.add(categoryLabel);
                labelY += labelHeight + 5;

                JLabel yearLabel = new JLabel("Viti: " + product.getVitiProdhimit());
                yearLabel.setBounds(labelX, labelY, labelWidth, labelHeight);
                yearLabel.setForeground(textColor);
                yearLabel.setFont(new Font("Serif", Font.PLAIN, 15));
                panel.add(yearLabel);
                labelY += labelHeight + 5;

                JLabel priceLabel = new JLabel("Çmimi: " + product.getCmimi() + " €");
                priceLabel.setBounds(labelX, labelY, labelWidth, labelHeight);
                priceLabel.setForeground(textColor);
                priceLabel.setFont(new Font("Serif", Font.BOLD, 16));
                panel.add(priceLabel);

                int btnWidth = (panelWidth - 40) / 2;
                int btnY = panelHeight - 70;

                JButton shtoButton = createStyledButton("Shto në karte", buttonColor);
                shtoButton.setBounds(15, btnY, btnWidth, 30);
                shtoButton.addActionListener(e -> {
                    Card.getInstance().addProduct(product);
                    JOptionPane.showMessageDialog(this, "Produkti u shtua në karte.");
                });
                panel.add(shtoButton);

                JButton hiqButton = createStyledButton("Hiq nga karta", buttonColor);
                hiqButton.setBounds(25 + btnWidth, btnY, btnWidth, 30);
                hiqButton.addActionListener(e -> {
                    Card.getInstance().removeProduct(product);
                    JOptionPane.showMessageDialog(this, "Produkti u hoq nga karta.");
                });
                panel.add(hiqButton);

                container.add(panel);

                count++;
                if (count % itemsPerRow == 0) {
                    x = 0;
                    y += panelHeight + spacing;
                } else {
                    x += panelWidth + spacing;
                }
            }

            int totalHeight = y + panelHeight;
            container.setPreferredSize(new Dimension(containerWidth, totalHeight));
            container.revalidate();
            container.repaint();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Serif", Font.PLAIN, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusable(false);
        return button;
    }

    public static void main(String[] args) {
        new CustomerPage();
    }
}
