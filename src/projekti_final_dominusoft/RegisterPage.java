
package projekti_final_dominusoft;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterPage extends JFrame implements ActionListener {

    private JTextField nameField, usernameField, surnameField, emailField;
    private JButton registerButton, dilButton;
    private JPasswordField passwordField;

    Color backgroundColor = new Color(0xF9F6F3);
    Color textColor = new Color(0x4E342E);
    Color buttonColor = new Color(0xA67C52);

    public RegisterPage() {
        setTitle("Register Page");

        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        setSize(screenSize.width, screenSize.height);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(backgroundColor);

        JLabel titleLabel = new JLabel("Register");
        titleLabel.setFont(new Font("Serif", Font.BOLD, 48));
        titleLabel.setForeground(textColor);
        add(titleLabel);

        JLabel nameLabel = new JLabel("Emri:");
        nameLabel.setForeground(textColor);
        nameLabel.setFont(new Font("Serif", Font.PLAIN, 20));
        add(nameLabel);
        nameField = new JTextField();
        nameField.setFont(new Font("Serif", Font.PLAIN, 18));
        add(nameField);

        JLabel surnameLabel = new JLabel("Mbiemri:");
        surnameLabel.setForeground(textColor);
        surnameLabel.setFont(new Font("Serif", Font.PLAIN, 20));
        add(surnameLabel);
        surnameField = new JTextField();
        surnameField.setFont(new Font("Serif", Font.PLAIN, 18));
        add(surnameField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setForeground(textColor);
        emailLabel.setFont(new Font("Serif", Font.PLAIN, 20));
        add(emailLabel);
        emailField = new JTextField();
        emailField.setFont(new Font("Serif", Font.PLAIN, 18));
        add(emailField);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setForeground(textColor);
        usernameLabel.setFont(new Font("Serif", Font.PLAIN, 20));
        add(usernameLabel);
        usernameField = new JTextField();
        usernameField.setFont(new Font("Serif", Font.PLAIN, 18));
        add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setForeground(textColor);
        passLabel.setFont(new Font("Serif", Font.PLAIN, 20));
        add(passLabel);
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Serif", Font.PLAIN, 18));
        add(passwordField);

        registerButton = createStyledButton("Regjistrohu", buttonColor);
        registerButton.addActionListener(this);
        add(registerButton);

        dilButton = createStyledButton("Dil", buttonColor);
        dilButton.addActionListener(e -> {
            dispose();
            new LogInPage();
        });
        add(dilButton);

        resizeComponents(getWidth(), getHeight());
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
    }

    private void resizeComponents(int w, int h) {
        JLabel titleLabel = (JLabel) getContentPane().getComponent(0);
        titleLabel.setBounds((int)(w * 0.43), (int)(h * 0.1), 250, 60);

        int labelX = (int)(w * 0.3);
        int fieldX = (int)(w * 0.48);
        int fieldWidth = (int)(w * 0.35);
        int fieldHeight = 40;
        int heightStep = (int)(h * 0.07);
        int startY = (int)(h * 0.2);
        int labelWidth = 150;
        int labelHeight = 35;

        int[] labelIndices = {1, 3, 5, 7, 9};
        for (int i = 0; i < labelIndices.length; i++) {
            Component c = getContentPane().getComponent(labelIndices[i]);
            c.setBounds(labelX, startY + heightStep * i, labelWidth, labelHeight);
        }

        int[] fieldIndices = {2, 4, 6, 8, 10};
        for (int i = 0; i < fieldIndices.length; i++) {
            Component c = getContentPane().getComponent(fieldIndices[i]);
            c.setBounds(fieldX, startY + heightStep * i, fieldWidth, fieldHeight);
        }

        registerButton.setBounds(fieldX, startY + heightStep * 6, 160, 50);
        dilButton.setBounds(fieldX + 180, startY + heightStep * 6, 160, 50);
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Serif", Font.PLAIN, 20));
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusable(false);
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String emri = nameField.getText();
        String mbiemri = surnameField.getText();
        String email = emailField.getText();
        String username = usernameField.getText();
        String password = String.valueOf(passwordField.getPassword());

        if (emri.isEmpty() || mbiemri.isEmpty() || email.isEmpty() || username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ploteso te gjitha fushat.");
            return;
        }

        try (Connection conn = DataBaseConnection.getConnection()) {
            String sql = "INSERT INTO customers (Emri, Mbiemri, Email, Username, Password) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, emri);
            stmt.setString(2, mbiemri);
            stmt.setString(3, email);
            stmt.setString(4, username);
            stmt.setString(5, password);

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Regjistrimi u krye me sukses!");
            dispose();
            new LogInPage();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Gabim gjate regjistrimit: " + ex.getMessage());
        }
    }

   
}
