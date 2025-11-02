package program6;

import javax.swing.*;
import java.awt.*;


public class RadioTuner extends JFrame
{

    RadioTuner()
{
    // Set the title and default close operation.
    this.setTitle("Client");
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    // Create the card layout container.
    CardLayout cardLayout = new CardLayout();
    JPanel container = new JPanel(cardLayout);

    //Create the Controllers next
    //Next, create the Controllers
    InitialControl ic = new InitialControl(container);
    LoginControl lc = new LoginControl(container);
    CreateAccountController cac = new CreateAccountController(container);
    StationControl sc = new StationControl(container);
    ConfigControl cc = new ConfigControl(container);


    // Create the four views. (need the controller to register with the Panels
    JPanel view1 = new InitialPanel(ic);
    JPanel view2 = new LoginPanel(lc);
    JPanel view3 =new CreateAccountPanel(cac);
    JPanel view4 = new StationPanel(sc);
    JPanel view5 = new ConfigPanel(cc);



    // Add the views to the card layout container.
    container.add(view1, "1");
    container.add(view2, "2");
    container.add(view3, "3");
    container.add(view4, "4");
    container.add(view5, "5");
    //sc.setStationPanel(view4);



    // Show the initial view in the card layout.
    cardLayout.show(container, "1");

    // Add the card layout container to the JFrame.
    this.add(container, BorderLayout.CENTER);

    // Show the JFrame.
    //this.setSize(550, 350);
    this.pack();
    this.setVisible(true);
}

    public static void main(String[] args)
    {
        new RadioTuner();
    }
}
