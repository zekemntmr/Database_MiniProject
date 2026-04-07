import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class mainFrame {
    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel mainPanel;

    private HashMap<String, String> users = new HashMap<>();

    public mainFrame() {
        frame = new JFrame("Login & Signup");
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(loginPanel(), "login");
        mainPanel.add(signupPanel(), "signup");

        frame.add(mainPanel);
        frame.setSize(350, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JPanel loginPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));

        JLabel title = new JLabel("Login", SwingConstants.CENTER);
        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        JButton goSignup = new JButton("Create Account");

        panel.add(title);
        panel.add(username);
        panel.add(password);
        panel.add(loginBtn);
        panel.add(goSignup);

        loginBtn.addActionListener(e -> {
            String user = username.getText();
            String pass = new String(password.getPassword());

            if (users.containsKey(user) && users.get(user).equals(pass)) {
                JOptionPane.showMessageDialog(frame, "Login Successful!");
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid Credentials!");
            }
        });

        goSignup.addActionListener(e -> cardLayout.show(mainPanel, "signup"));

        return panel;
    }

    private JPanel signupPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));

        JLabel title = new JLabel("Signup", SwingConstants.CENTER);
        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();

        JButton signupBtn = new JButton("Signup");
        JButton goLogin = new JButton("Back to Login");

        panel.add(title);
        panel.add(username);
        panel.add(password);
        panel.add(signupBtn);
        panel.add(goLogin);

        signupBtn.addActionListener(e -> {
            String user = username.getText();
            String pass = new String(password.getPassword());

            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Fill all fields!");
                return;
            }

            if (users.containsKey(user)) {
                JOptionPane.showMessageDialog(frame, "User already exists!");
            } else {
                users.put(user, pass);
                JOptionPane.showMessageDialog(frame, "Signup Successful!");
                cardLayout.show(mainPanel, "login");
            }
        });

        goLogin.addActionListener(e -> cardLayout.show(mainPanel, "login"));

        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AuthGUI::new);
    }
}