package program6;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginControl implements ActionListener
{
    private JPanel container;


    // Constructor for the login controller.
    public LoginControl(JPanel container)
    {
        this.container = container;

    }

    // Handle button clicks.
    public void actionPerformed(ActionEvent ae)
    {
        // Get the name of the button clicked.
        String command = ae.getActionCommand();
        //String username = .getUsername();

        // The Cancel button takes the user back to the initial panel.
        if (command == "Cancel")
        {
            CardLayout cardLayout = (CardLayout)container.getLayout();
            cardLayout.show(container, "1");
        }

        // The Submit button submits the login information to the server.
        else if (command == "Submit")
        {
            // Get the username and password the user entered.
            LoginPanel loginPanel = (LoginPanel)container.getComponent(1);
            /*
            String userName = loginPanel.getUsername();
            String password = loginPanel.getPassword();
            //String confirmPassword = loginPanel.getPassword();

             */

            LoginData data = new LoginData(loginPanel.getUsername(), loginPanel.getPassword());
            boolean validCreds = data.credentialsAreValid();

            // Check the validity of the information locally first.
            if (data.getUsername().equals("") || data.getPassword().equals(""))
            {
                displayError("You must enter a username and password.");
                return;
            }
            if (validCreds) {
                //SEND TO THE NEXT LEVEL
                StationPanel stationPanel = (StationPanel)container.getComponent(3);
                CardLayout cardLayout = (CardLayout)container.getLayout();
                cardLayout.show(container, "4");
            }
            if (!validCreds) {
                displayError("Invalid username or password.");
                return;
            }


            // Submit the login information to the server.

        }
    }

    // After the login is successful, set the User object and display the contacts screen. - this method would be invoked by
    //the ChatClient
    public void loginSuccess()
    {

    }

    // Method that displays a message in the error - could be invoked by ChatClient or by this class (see above)
    public void displayError(String error)
    {
        LoginPanel loginPanel = (LoginPanel)container.getComponent(1);
        loginPanel.setError(error);
    }

    public void getPassword()
    {

    }
}
