package program6;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CreateAccountController implements ActionListener
{
    private JPanel container;

    public CreateAccountController(JPanel container)
    {
        this.container = container;

    }

    public void actionPerformed(ActionEvent ae)
    {
        String command = ae.getActionCommand();

        if (command == "Cancel")
        {
            CardLayout cardLayout = (CardLayout) container.getLayout();
            cardLayout.show(container, "1");
        }
        if (command == "Create Account")
        {
            CreateAccountPanel createPanel = (CreateAccountPanel) container.getComponent(2);
            String username = createPanel.getUsername();
            String password = createPanel.getPassword();
            String password2 = createPanel.getPassword2();

            if (password.equals(password2))
            {

                LoginData loginData = new LoginData(username, password);
                boolean ifUser = loginData.ifUserExists();

                if (ifUser)
                {
                    createPanel.setErrorMessage("Username already exists");
                }
                else {
                    loginData.saveUser();
                    createPanel.setErrorMessage("Account created! Go back to Login Page");
                }


            } else
            {
                createPanel.setErrorMessage("Passwords do not match");
            }
        }
    }
}
