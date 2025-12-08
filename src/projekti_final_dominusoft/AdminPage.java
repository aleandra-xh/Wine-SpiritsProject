
package projekti_final_dominusoft;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AdminPage extends JFrame implements ActionListener {
    private JTextField nameField, placeField, categoryField, yearField, imagepathField, priceField;
    private JTextField deleteNameField, deleteCategoryField;
    private JButton shtoButton, fshiButton, dilButton;
    private JPanel shtoPanel, fshiPanel;
    private JComboBox<String> typeComboBox;

    Color backgroundColor = new Color(0xF9F6F3);
    Color textColor = new Color(0x4E342E);
    Color buttonColor = new Color(0xA67C52);
    Color borderColor = new Color(0xD7CCC8);

    public AdminPage() {
        setTitle("Welcome Admin");

        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        int w = screenSize.width;
        int h = screenSize.height;

        setSize(w, h);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(backgroundColor);

        JLabel typeLabel = new JLabel("Çfare deshironi te beni?");
        typeLabel.setBounds((int)(w * 0.39), (int)(h * 0.04), 300, 30);
        typeLabel.setForeground(textColor);
        typeLabel.setFont(new Font("Serif", Font.BOLD, 18));
        add(typeLabel);

        String[] types = {"Shto produkt", "Fshi produkt"};
        typeComboBox = new JComboBox<>(types);
        typeComboBox.setBounds((int)(w * 0.55), (int)(h * 0.04), 200, 30);
        typeComboBox.setBackground(Color.WHITE);
        typeComboBox.setForeground(textColor);
        typeComboBox.setFont(new Font("Serif", Font.PLAIN, 16));
        typeComboBox.addActionListener(e -> nderroPanel());
        add(typeComboBox);

        shtoButton = createStyledButton("Shto produkt", buttonColor);
        shtoButton.setBounds((int)(w * 0.43), (int)(h * 0.7), 150, 40);
        shtoButton.addActionListener(this);
        add(shtoButton);

        fshiButton = createStyledButton("Fshi produkt", buttonColor);
        fshiButton.setBounds((int)(w * 0.43), (int)(h * 0.7), 150, 40);
        fshiButton.addActionListener(this);
        add(fshiButton);

        dilButton = createStyledButton("Dil", buttonColor);
        dilButton.setBounds((int)(w * 0.55), (int)(h * 0.7), 150, 40);
        dilButton.addActionListener(e -> {
            dispose();
            new LogInPage();
        });
        add(dilButton);

        buildShtoPanel(w, h);
        buildFshiPanel(w, h);

        add(shtoPanel);
        add(fshiPanel);

        nderroPanel();
        setVisible(true);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private void buildShtoPanel(int w, int h) {
        shtoPanel = new JPanel(null);
        shtoPanel.setBounds((int)(w * 0.3), (int)(h * 0.13), (int)(w * 0.4), (int)(h * 0.45));
        shtoPanel.setBackground(backgroundColor);
        shtoPanel.setBorder(BorderFactory.createLineBorder(borderColor, 1, true));

        nameField = addFieldToPanel(shtoPanel, "Emri:", 0);
        placeField = addFieldToPanel(shtoPanel, "Vendi i Prodhimit:", 1);
        categoryField = addFieldToPanel(shtoPanel, "Kategoria:", 2);
        yearField = addFieldToPanel(shtoPanel, "Viti Prodhimit:", 3);
        priceField = addFieldToPanel(shtoPanel, "Çmimi:", 4);
        imagepathField = addFieldToPanel(shtoPanel, "Path i fotos:", 5);
    }

    private void buildFshiPanel(int w, int h) {
        fshiPanel = new JPanel(null);
        fshiPanel.setBounds((int)(w * 0.3), (int)(h * 0.13), (int)(w * 0.4), (int)(h * 0.25));
        fshiPanel.setBackground(backgroundColor);
        fshiPanel.setBorder(BorderFactory.createLineBorder(borderColor, 1, true));

        deleteNameField = addFieldToPanel(fshiPanel, "Emri:", 0);
        deleteCategoryField = addFieldToPanel(fshiPanel, "Kategoria:", 1);
    }

    private JTextField addFieldToPanel(JPanel panel, String labelText, int row) {
        int y = 10 + (row * 50);
        JLabel label = new JLabel(labelText);
        label.setBounds(10, y, 150, 30);
        label.setForeground(textColor);
        label.setFont(new Font("Serif", Font.PLAIN, 16));
        panel.add(label);
        JTextField field = new JTextField();
        field.setBounds(180, y, 300, 30);
        panel.add(field);
        return field;
    }

    private void nderroPanel() {
        String selected = (String) typeComboBox.getSelectedItem();
        boolean isShto = selected.equals("Shto produkt");
        shtoPanel.setVisible(isShto);
        shtoButton.setVisible(isShto);
        fshiPanel.setVisible(!isShto);
        fshiButton.setVisible(!isShto);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == shtoButton) {
            try (Connection conn = DataBaseConnection.getConnection()) {
                String sql = "INSERT INTO products (Emri, `Vendi Prodhimit`, Kategoria, `Viti Prodhimit`, Cmimi, Image_path) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, nameField.getText());
                stmt.setString(2, placeField.getText());
                stmt.setString(3, categoryField.getText());
                stmt.setString(4, yearField.getText());
                stmt.setString(5, priceField.getText());
                stmt.setString(6, imagepathField.getText());
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Produkti u shtua me sukses.");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Gabim gjate shtimit.");
            }
        } else if (e.getSource() == fshiButton) {
            try (Connection conn = DataBaseConnection.getConnection()) {
                String sql = "DELETE FROM products WHERE Emri = ? AND Kategoria = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, deleteNameField.getText());
                stmt.setString(2, deleteCategoryField.getText());
                int rows = stmt.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "Produkti u fshi me sukses.");
                } else {
                    JOptionPane.showMessageDialog(this, "Produkti nuk u gjet.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Gabim gjate fshirjes.");
            }
        }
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
