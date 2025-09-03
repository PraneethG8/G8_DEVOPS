package devops;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class signup extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton signupBtn, clearBtn;

    // Shared storage for users (username -> password)
    public static HashMap<String, String> users = new HashMap<>();

    public signup() {
        setTitle("Signup Page");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        JLabel userLabel = new JLabel("Choose Username:");
        usernameField = new JTextField();

        JLabel passLabel = new JLabel("Choose Password:");
        passwordField = new JPasswordField();

        signupBtn = new JButton("Signup");
        clearBtn = new JButton("Clear");

        add(userLabel);
        add(usernameField);
        add(passLabel);
        add(passwordField);
        add(signupBtn);
        add(clearBtn);

        // Signup action
        signupBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String user = usernameField.getText().trim();
                String pass = new String(passwordField.getPassword());

                if (user.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter all fields!");
                } else if (users.containsKey(user)) {
                    JOptionPane.showMessageDialog(null, "Username already exists!");
                } else {
                    users.put(user, pass);
                    JOptionPane.showMessageDialog(null, "Signup successful! Now login using this account.");
                }
            }
        });

        // Clear action
        clearBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                usernameField.setText("");
                passwordField.setText("");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new signup();
    }
}