import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame {

    JTextField username;
    JPasswordField password;

    public Login() {
        setTitle("Blood Bank Management System");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("Blood Bank Login");
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel userLabel = new JLabel("Username:");
        username = new JTextField(15);

        JLabel passLabel = new JLabel("Password:");
        password = new JPasswordField(15);

        JButton loginButton = new JButton("Login");

        loginButton.addActionListener(e -> {
            String user = username.getText();
            String pass = new String(password.getPassword());

            if (user.equals("admin") && pass.equals("1234")) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password");
            }
        });

        setLayout(new GridLayout(5, 2, 10, 10));

        add(title);
        add(new JLabel(""));
        add(userLabel);
        add(username);
        add(passLabel);
        add(password);
        add(new JLabel(""));
        add(loginButton);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Login();
    }
}