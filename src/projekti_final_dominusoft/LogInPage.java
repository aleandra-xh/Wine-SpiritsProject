
package projekti_final_dominusoft;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LogInPage extends JFrame {
    JLabel l, l1, l2;
    JTextField tf1;
    JPasswordField tf2;
    JButton b1, b2;

    Color backgroundColor = new Color(0xF9F6F3);
    Color textColor = new Color(0x4E342E);
    Color buttonColor = new Color(0xA67C52);

    public LogInPage() {
        setTitle("Login Page");

     
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        int w = screenSize.width;
        int h = screenSize.height;
        setSize(w, h);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(backgroundColor);

        l = new JLabel("Log In");
        l.setFont(new Font("Serif", Font.BOLD, 40));
        l.setForeground(textColor);
        l.setBounds((int)(w * 0.43), (int)(h * 0.1), 200, 60);

        l1 = new JLabel("Username:");
        l1.setFont(new Font("Serif", Font.PLAIN, 20));
        l1.setForeground(textColor);
        l1.setBounds((int)(w * 0.35), (int)(h * 0.25), 120, 30);

        tf1 = new JTextField();
        tf1.setFont(new Font("Serif", Font.PLAIN, 18));
        tf1.setBounds((int)(w * 0.43), (int)(h * 0.25), 300, 35);

        l2 = new JLabel("Password:");
        l2.setFont(new Font("Serif", Font.PLAIN, 20));
        l2.setForeground(textColor);
        l2.setBounds((int)(w * 0.35), (int)(h * 0.33), 120, 30);

        tf2 = new JPasswordField();
        tf2.setFont(new Font("Serif", Font.PLAIN, 18));
        tf2.setBounds((int)(w * 0.43), (int)(h * 0.33), 300, 35);

        b1 = createStyledButton("Login", buttonColor);
        b1.setBounds((int)(w * 0.43), (int)(h * 0.42), 120, 40);
        b1.addActionListener(e -> handleLogin());

        b2 = createStyledButton("Regjistrohu", buttonColor);
        b2.setBounds((int)(w * 0.53), (int)(h * 0.42), 120, 40);
        b2.addActionListener(e -> registerlogin());

        add(l);
        add(l1);
        add(tf1);
        add(l2);
        add(tf2);
        add(b1);
        add(b2);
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

    private void handleLogin() {
        String username = tf1.getText();
        String password = String.valueOf(tf2.getPassword());

        try (Connection conn = DataBaseConnection.getConnection()) {

            String adminQuery = "SELECT * FROM admin WHERE username = ? AND password = ?";
            PreparedStatement adminStmt = conn.prepareStatement(adminQuery);
            adminStmt.setString(1, username);
            adminStmt.setString(2, password);
            ResultSet adminRs = adminStmt.executeQuery();

            if (adminRs.next()) {
                String name = adminRs.getString("Emri");
                JOptionPane.showMessageDialog(this, "Miresevini, " + name + "!", "Login i suksesshem", JOptionPane.INFORMATION_MESSAGE);
                dispose();
                new AdminPage();
                return;
            }

            String customerQuery = "SELECT * FROM customers WHERE username = ? AND password = ?";
            PreparedStatement custStmt = conn.prepareStatement(customerQuery);
            custStmt.setString(1, username);
            custStmt.setString(2, password);
            ResultSet custRs = custStmt.executeQuery();

            if (custRs.next()) {
                String name = custRs.getString("Emri");
                JOptionPane.showMessageDialog(this, "Miresevini, " + name + "!");
                dispose();
                new CustomerPage();
                return;
            }

            JOptionPane.showMessageDialog(this, "Username ose password i pasakte.");

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Gabim gjate lidhjes me databazen: " + ex.getMessage());
        }
    }

    private void registerlogin() {
        dispose();
        new RegisterPage();
    }

   
}
