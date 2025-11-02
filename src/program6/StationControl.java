package program6;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StationControl implements ActionListener
{
    private JPanel container;
    private StationPanel stationPanel;
    private StationsData data;
    JavaStreaming stream =  new JavaStreaming();

    StationControl(JPanel container)
    {
        this.container = container;
    }
    @Override
    public void actionPerformed(ActionEvent e)
    {
        String command = e.getActionCommand();
        //StationsData.Station[] stations = getStationButtons();
        stationPanel = (StationPanel)  container.getComponent(3);


        if (command.equals("AM"))
        {
            stationPanel.amFMButton.setText("FM");
            String[] fmNames = getFMStationNames();
            stationPanel.updateStationButtons(fmNames, this);
            return;
        }

        else if (command.equals("FM"))
        {
            stationPanel.getAmFMButton().setText("AM");
            String[] amNames = getAMStationNames();
            stationPanel.updateStationButtons(amNames, this);
            return;
        }

        else if (command.equals("Configuration"))
        {
            ConfigPanel configPanel = (ConfigPanel)container.getComponent(4);
            CardLayout cardLayout = (CardLayout) container.getLayout();
            cardLayout.show(container, "5");

        }
        else {

            if (stationPanel.getAmFMButton().getText().equals("FM"))
            {
                String[] fmNames = getFMStationNames();
                for (String fmName : fmNames)
                {
                    if (command.equals(fmName))
                    {
                        if (stream.url != null)
                        {
                            stream.close();
                        }
                        stationPanel.stationLabel.setText("Now Playing - " + fmName + " " + stationPanel.getAmFMButton().getText());

                        stream.setURL("http://playerservices.streamtheworld.com/api/livestream-redirect/" + fmName
                                + stationPanel.getAmFMButton().getText() + ".mp3");
                        stream.play();
                    }
                }
            }

            if (stationPanel.getAmFMButton().getText().equals("AM"))
            {
                String[] amNames = getAMStationNames();
                for (String amName : amNames)
                {
                    if (command.equals(amName))
                    {
                        if (stream.url != null)
                        {
                            stream.close();
                        }
                        stationPanel.stationLabel.setText("Now Playing - " + amName + " " + stationPanel.getAmFMButton().getText());
                        stream.setURL("http://playerservices.streamtheworld.com/api/livestream-redirect/" + amName
                                + stationPanel.getAmFMButton().getText() + ".mp3");
                        stream.play();
                    }
                }
            }
        }



    }

    public StationsData.Station[] getStationButtons()
    {
        StationsData stationsData = new StationsData();
        // gettting array of stations


        return stationsData.getStationsData();
    }

    public String[] getStationNames()
    {
        StationsData stationsData = new StationsData();
        String[] returnString = new String[stationsData.getStationsData().length];
        stationsData.getStationsData();

        for (int i = 0; i < stationsData.getStationsData().length; i++) {
            returnString[i] = stationsData.getStationsData()[i].getStationName();
        }
        return returnString;
    }

    public void resizeArray(String[] arr)
    {
        String[] temp = new String[arr.length];
        int i=0;
        //StationsData.Station[] temp = new StationsData.Station[stations.length];

        while (arr[i] != null) {
            temp[i] = arr[i];
        }
        //stations = new StationsData.Station[i];
        arr = new String[i];

        for (int j=0;j<arr.length;j++)
        {
            arr[j] = temp[j];
        }

    }

    public String[] getAMStationNames()
    {
        StationsData stationsData = new StationsData();
        String[] namesString = new String[stationsData.getStationsData().length];
        stationsData.getStationsData();

        for (int i = 0; i < stationsData.getStationsData().length; i++)
        {
            //accessing data to check if is AM
            if (stationsData.getStationsData()[i].getStationAM().equals("AM"))
            {
                namesString[i] = stationsData.getStationsData()[i].getStationName();
            }
        }
        return namesString;
    }

    public String[] getFMStationNames()
    {
        StationsData stationsData = new StationsData();
        String[] namesString = new String[stationsData.getStationsData().length];
        stationsData.getStationsData();

        for (int i = 0; i < stationsData.getStationsData().length; i++)
        {
            //accessing data to check if is AM
            if (stationsData.getStationsData()[i].getStationAM().equals("FM"))
            {
                namesString[i] = stationsData.getStationsData()[i].getStationName();
            }
        }
        return namesString;
    }

    public void setStationPanel(StationPanel sp) {
        this.stationPanel = sp;
    }

}
