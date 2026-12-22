package ui;

import model.User;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class LoginFrame extends JFrame {
    private final Map<String, User> users;
    private long nextId = 2;

    private final JTextField usernameField;
    private final JPasswordField passwordField;
    private final JLabel statusLabel;

    public LoginFrame(Map<String, User> users) {
        this.users = users;

        Color bgColor = new Color(252, 245, 250);       // fundal roz-alb foarte deschis
        Color primaryColor = new Color(147, 51, 234);   // mov principal
        Color accentColor = new Color(236, 72, 153);    // roz accent
        Color borderColor = new Color(233, 213, 255);   // lavanda deschis
        Color textColor = new Color(59, 7, 100);        // mov inchis pentru text
        Color mutedColor = new Color(168, 85, 247);     // mov mai bland pentru subtitlu
        Color errorColor = new Color(219, 39, 119);     // roz inchis pentru erori

        setTitle("AdaptStudy - Autentificare");
        setSize(420, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel rootPanel = new JPanel();
        rootPanel.setBackground(bgColor);
        rootPanel.setLayout(new BoxLayout(rootPanel, BoxLayout.Y_AXIS));
        rootPanel.setBorder(new EmptyBorder(30, 35, 30, 35));

        // Card alb central
        JPanel cardPanel = new JPanel();
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(229, 231, 235), 1),
                new EmptyBorder(25, 25, 25, 25)
        ));

        JLabel titleLabel = new JLabel("AdaptStudy");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setForeground(primaryColor);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Planificator inteligent de studiu");
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitleLabel.setForeground(mutedColor);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        userLabel.setForeground(textColor);
        userLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        usernameField = createStyledTextField();

        JLabel passLabel = new JLabel("Parola");
        passLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        passLabel.setForeground(textColor);
        passLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        passwordField = new JPasswordField();
        styleInputField(passwordField);

        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        statusLabel.setForeground(errorColor);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Butoane
        JPanel buttonsPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonsPanel.setBackground(Color.WHITE);
        buttonsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        JButton loginButton = new JButton("Autentificare");
        stylePrimaryButton(loginButton, primaryColor);

        JButton registerButton = new JButton("Creeaza cont");
        styleSecondaryButton(registerButton, primaryColor);

        buttonsPanel.add(loginButton);
        buttonsPanel.add(registerButton);

        // Asamblare card
        cardPanel.add(titleLabel);
        cardPanel.add(Box.createVerticalStrut(4));
        cardPanel.add(subtitleLabel);
        cardPanel.add(Box.createVerticalStrut(20));
        cardPanel.add(userLabel);
        cardPanel.add(Box.createVerticalStrut(5));
        cardPanel.add(usernameField);
        cardPanel.add(Box.createVerticalStrut(12));
        cardPanel.add(passLabel);
        cardPanel.add(Box.createVerticalStrut(5));
        cardPanel.add(passwordField);
        cardPanel.add(Box.createVerticalStrut(10));
        cardPanel.add(statusLabel);
        cardPanel.add(Box.createVerticalStrut(12));
        cardPanel.add(buttonsPanel);

        rootPanel.add(cardPanel);
        setContentPane(rootPanel);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleRegister();
            }
        });
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField();
        styleInputField(field);
        return field;
    }

    private void styleInputField(JTextField field) {
        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(209, 213, 219), 1),
                new EmptyBorder(6, 10, 6, 10)
        ));
    }

    private void stylePrimaryButton(JButton button, Color primaryColor) {
        button.setBackground(primaryColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(8, 12, 8, 12));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void styleSecondaryButton(JButton button, Color primaryColor) {
        button.setBackground(Color.WHITE);
        button.setForeground(primaryColor);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(primaryColor, 1),
                new EmptyBorder(8, 12, 8, 12)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Completeaza username-ul si parola.");
            return;
        }

        if (!users.containsKey(username)) {
            statusLabel.setText("Userul nu exista. Apasa 'Creeaza cont'.");
            return;
        }

        User existingUser = users.get(username);
        if (existingUser.getPasswordHash().equals(password)) {
            DashboardFrame dashboard = new DashboardFrame(existingUser, users);
            dashboard.setVisible(true);
            dispose();
        } else {
            statusLabel.setText("Parola gresita pentru " + username + ".");
        }
    }

    private void handleRegister() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Completeaza username-ul si parola.");
            return;
        }

        if (users.containsKey(username)) {
            statusLabel.setText("Username-ul este deja folosit.");
            return;
        }

        User newUser = new User(nextId++, username, username + "@example.com", password);
        users.put(username, newUser);

        statusLabel.setText(" ");
        JOptionPane.showMessageDialog(this, "Cont creat cu succes pentru " + username + "!");
        passwordField.setText("");
    }

    public static void main(String[] args) {
        Map<String, User> users = new HashMap<>();
        users.put("ruxi", new User(1L, "ruxi", "ruxi@example.com", "parola123"));

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                LoginFrame frame = new LoginFrame(users);
                frame.setVisible(true);
            }
        });
    }
}