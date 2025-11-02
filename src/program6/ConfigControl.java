package program6;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ConfigControl implements ActionListener
{
    private JPanel container;

    public ConfigControl(JPanel container)
    {
        this.container = container;
    }

    @Override
    public void actionPerformed(ActionEvent ae)
    {
        String command = ae.getActionCommand();

        if (command.equals("Channels"))
        {
            StationPanel stationPanel = (StationPanel)container.getComponent(3);
            CardLayout cardLayout = (CardLayout)container.getLayout();
            cardLayout.show(container, "4");
        }
        else if(command.equals("Submit"))
        {
            ConfigPanel configPanel = (ConfigPanel)container.getComponent(4);

            String bandText = configPanel.getBandText();
            String coverLettersText = configPanel.getCoverLettersText();
            String cityText = configPanel.getCityText();

            StationsData stationsData = new StationsData();
            stationsData.addStation(bandText, coverLettersText, cityText);

            configPanel.clearFields();


        }

    }
}
