package devops;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class login extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginBtn, clearBtn;

    public login() {
        setTitle("Login Page");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        JLabel userLabel = new JLabel("Username:");
        usernameField = new JTextField();

        JLabel passLabel = new JLabel("Password:");
        passwordField = new JPasswordField();

        loginBtn = new JButton("Login");
        clearBtn = new JButton("Clear");

        add(userLabel);
        add(usernameField);
        add(passLabel);
        add(passwordField);
        add(loginBtn);
        add(clearBtn);

        // Login action
        loginBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String user = usernameField.getText().trim();
                String pass = new String(passwordField.getPassword());

                if (signup.users.containsKey(user) && signup.users.get(user).equals(pass)) {
                    JOptionPane.showMessageDialog(null, "Login Successful! Welcome " + user);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Username or Password!");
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
        new login();
    }
}
