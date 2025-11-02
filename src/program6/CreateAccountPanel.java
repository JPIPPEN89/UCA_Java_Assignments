package program6;

import javax.swing.*;
import java.awt.*;

public class CreateAccountPanel extends JPanel {

    private JTextField username;
    private JPasswordField password;
    private JPasswordField password2;
    private JLabel errorLabel;

    public String getUsername() {
        return username.getText();
    }

    public void setErrorMessage(String errorMsg)
    {
        errorLabel.setText(errorMsg);
    }

    public String getPassword() {
        return new String(password.getPassword());
    }

    public String getPassword2() {
        return new String(password2.getPassword());
    }

    // Show an inline error message in red at the top of the panel
    public void setError(String error) {
        errorLabel.setText(error);
    }

    public CreateAccountPanel(CreateAccountController cac) {
        // the whole panel uses BorderLayout so we can have "top info" and "form"
        setLayout(new BorderLayout(10, 10));

        // ===== TOP LABEL AREA =====
        JPanel labelPanel = new JPanel(new GridLayout(3, 1, 5, 5));

        errorLabel = new JLabel("", JLabel.CENTER);
        errorLabel.setForeground(Color.RED);

        JLabel instructionLabel = new JLabel(
                "Enter a username and a password to create an account",
                JLabel.CENTER
        );
        JLabel instructionLabel2 = new JLabel(
                "Your password must be at least 6 characters.",
                JLabel.CENTER
        );

        labelPanel.add(errorLabel);
        labelPanel.add(instructionLabel);
        labelPanel.add(instructionLabel2);

        add(labelPanel, BorderLayout.NORTH);

        // ===== FORM AREA =====
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        // username row
        formPanel.add(new JLabel("Username:", JLabel.RIGHT));
        username = new JTextField(15);
        formPanel.add(username);

        // password row
        formPanel.add(new JLabel("Password:", JLabel.RIGHT));
        password = new JPasswordField(15);
        formPanel.add(password);

        // verify password row
        formPanel.add(new JLabel("Verify Password:", JLabel.RIGHT));
        password2 = new JPasswordField(15);
        formPanel.add(password2);

        add(formPanel, BorderLayout.CENTER);

        // ===== BUTTON AREA =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton submitBtn = new JButton("Create Account");
        submitBtn.addActionListener(cac);
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(cac);

        buttonPanel.add(submitBtn);
        buttonPanel.add(cancelBtn);

        add(buttonPanel, BorderLayout.SOUTH);
    }
}