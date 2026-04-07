import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JProgressBar;

public class PasswordStrengthChecker extends JFrame {

    private JProgressBar jProgressBar;
    private JPasswordField passwordField;
    private JButton btnCalculate;
    private JLabel lblStrength;
    private JCheckBox showPasswordCheckBox;

    public PasswordStrengthChecker() {
        // Set frame properties
        this.setTitle("Password Strength Checker");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setBounds(500, 250, 500, 200); // Adjusted size
        this.setLayout(new FlowLayout());

        // Initialize password field
        passwordField = new JPasswordField(25);

        // Initialize strength label
        lblStrength = new JLabel("Strength: ");

        // Panel for label and progress bar
        JPanel panel = new JPanel();

        // Initialize progress bar
        jProgressBar = new JProgressBar();
        jProgressBar.setMinimum(0);
        jProgressBar.setMaximum(100);
        jProgressBar.setStringPainted(true);

        // Add label and progress bar to panel
        panel.add(lblStrength);
        panel.add(jProgressBar);

        // Button to calculate password strength
        btnCalculate = new JButton("Calculate");
        btnCalculate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                char[] passwordChars = passwordField.getPassword();
                String password = new String(passwordChars);

                if (password.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Enter password");
                    return;
                }

                int progressBarValue = checkPassword(password);
                jProgressBar.setValue(progressBarValue);
                lblStrength.setText("Strength: " + getStrengthLabel(progressBarValue));
            }
        });

        // Checkbox to show/hide password
        showPasswordCheckBox = new JCheckBox("Show Password");
        showPasswordCheckBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (showPasswordCheckBox.isSelected()) {
                    passwordField.setEchoChar((char) 0);
                } else {
                    passwordField.setEchoChar('\u2022'); // Bullet character
                }
            }
        });

        // Set font
        Font font = new Font("Arial", Font.PLAIN, 20);
        passwordField.setFont(font);
        btnCalculate.setFont(font);
        jProgressBar.setFont(font);
        lblStrength.setFont(font);
        showPasswordCheckBox.setFont(font);

        // Add components to frame
        this.getContentPane().add(passwordField);
        this.getContentPane().add(showPasswordCheckBox);
        this.getContentPane().add(panel);
        this.getContentPane().add(btnCalculate);

        // Make frame visible
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new PasswordStrengthChecker();
    }

    // Calculate password strength
    protected int checkPassword(String password) {
        int totalProgressBarValue = 0;

        if (hasMoreThan8Characters(password)) totalProgressBarValue += 20;
        if (containsDigit(password)) totalProgressBarValue += 20;
        if (containsLowerCase(password)) totalProgressBarValue += 20;
        if (containsUpperCase(password)) totalProgressBarValue += 20;
        if (containsSpecialCharacters(password)) totalProgressBarValue += 20;

        return totalProgressBarValue;
    }

    // Convert progress bar value to label
    private String getStrengthLabel(int progressBarValue) {
        if (progressBarValue >= 80) return "Strong";
        else if (progressBarValue >= 60) return "Medium";
        else if (progressBarValue >= 40) return "Weak";
        else return "Very Weak";
    }

    private boolean containsLowerCase(String password) {
        return password.chars().anyMatch(Character::isLowerCase);
    }

    private boolean containsUpperCase(String password) {
        return password.chars().anyMatch(Character::isUpperCase);
    }

    private boolean containsDigit(String password) {
        return password.chars().anyMatch(Character::isDigit);
    }

    private boolean containsSpecialCharacters(String password) {
        return password.chars().anyMatch(ch -> ",.;:!@#$%*".indexOf(ch) != -1);
    }

    private boolean hasMoreThan8Characters(String password) {
        return password.length() > 8;
    }
}

