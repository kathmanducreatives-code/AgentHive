
package view;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginFrame() {

        // Main window configuration
        setTitle(AgentHiveTheme.WINDOW_TITLE + " — Login");
        setSize(1000, 650);
        setMinimumSize(new Dimension(500, 540));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main background
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(AgentHiveTheme.MIDNIGHT);

        // Login card
        JPanel loginCard = new JPanel();
        loginCard.setLayout(new BoxLayout(loginCard, BoxLayout.Y_AXIS));
        loginCard.setBackground(Color.WHITE);
        loginCard.setPreferredSize(new Dimension(390, 425));

        loginCard.setBorder(new CompoundBorder(
            new LineBorder(AgentHiveTheme.HONEY, 1, true),
            new EmptyBorder(30, 30, 30, 30)
        ));

        // Application title
        JLabel title = new JLabel(AgentHiveTheme.NAME);
        title.setFont(new Font("SansSerif", Font.BOLD, 27));
        title.setForeground(AgentHiveTheme.MIDNIGHT);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Application subtitle
        JLabel subtitle = new JLabel(AgentHiveTheme.SUBTITLE);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(AgentHiveTheme.MUTED_TEXT);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Login heading
        JLabel loginHeading = new JLabel("Administrator Login");
        loginHeading.setFont(new Font("SansSerif", Font.BOLD, 20));
        loginHeading.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Username label
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Username input
        usernameField = new JTextField();
        styleInput(usernameField);

        // Password label
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Password input
        passwordField = new JPasswordField();
        styleInput(passwordField);

        // Login button
        loginButton = new JButton("Login");
        loginButton.setUI(new BasicButtonUI());
        loginButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        loginButton.setBackground(AgentHiveTheme.HONEY);
        loginButton.setForeground(AgentHiveTheme.MIDNIGHT);
        loginButton.setOpaque(true);
        loginButton.setBorderPainted(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginButton.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 44)
        );
        loginButton.setPreferredSize(new Dimension(330, 44));

        // Add components to the login card
        loginCard.add(title);
        loginCard.add(Box.createVerticalStrut(5));
        loginCard.add(subtitle);

        loginCard.add(Box.createVerticalStrut(25));
        loginCard.add(loginHeading);

        loginCard.add(Box.createVerticalStrut(22));
        loginCard.add(usernameLabel);
        loginCard.add(Box.createVerticalStrut(7));
        loginCard.add(usernameField);

        loginCard.add(Box.createVerticalStrut(17));
        loginCard.add(passwordLabel);
        loginCard.add(Box.createVerticalStrut(7));
        loginCard.add(passwordField);

        loginCard.add(Box.createVerticalStrut(25));
        loginCard.add(loginButton);

        // Centre the card inside the main background
        background.add(loginCard);

        // Display the background inside the window
        setContentPane(background);
    }

    // Reusable method for styling input fields
    private void styleInput(JTextField field) {

        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setBackground(Color.WHITE);
        field.setForeground(AgentHiveTheme.MIDNIGHT);

        field.setPreferredSize(new Dimension(330, 40));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        field.setBorder(new CompoundBorder(
            new LineBorder(AgentHiveTheme.BORDER, 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
    }



public String getUsername() {
    return usernameField.getText().trim();
}

public char[] getPassword() {
    return passwordField.getPassword();
}

public JButton getLoginButton() {
    return loginButton;
}

public void clearPassword() {
    passwordField.setText("");
}

public void showError(String message) {

    JOptionPane.showMessageDialog(
        this,
        message,
        "Login Error",
        JOptionPane.ERROR_MESSAGE
    );
}

}


