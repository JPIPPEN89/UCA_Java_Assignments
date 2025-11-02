package program6;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InitialControl implements ActionListener
{
    private JPanel container;

    public InitialControl(JPanel container)
    {
        this.container = container;
    }

    public void actionPerformed(ActionEvent ae)
    {
        // Get the name of the button clicked.
        String command = ae.getActionCommand();

        // The Login button takes the user to the login panel.
        if (command.equals("Login"))
        {
            LoginPanel loginPanel = (LoginPanel)container.getComponent(1);
            //loginPanel.setError("The username and password are incorrect");
            CardLayout cardLayout = (CardLayout)container.getLayout();
            cardLayout.show(container, "2");

        }

        // The Create button takes the user to the create account panel.
        else if (command.equals("Create"))
        {
            CreateAccountPanel createAccountPanel = (CreateAccountPanel)container.getComponent(2);
            CardLayout cardLayout = (CardLayout)container.getLayout();
            cardLayout.show(container, "3");
        }
    }
}
