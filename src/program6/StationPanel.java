package program6;

import javax.swing.*;
import java.awt.*;

public class StationPanel extends JPanel

{
    protected JButton amFMButton;
    protected JScrollPane scrollPane;
    protected JLabel stationLabel;
    //protected JButton[] amButtons;
    protected JButton[] amFMButtons =  new JButton[6];
    protected JPanel scrollButtonPanel;

    public StationPanel(StationControl sc)
    {
        setLayout(new BorderLayout(10, 10));


        JLabel stationNameLabel = new JLabel("Select a Station", JLabel.CENTER);
        amFMButton = new JButton("AM");
        amFMButton.addActionListener(sc);

        JPanel topPanel = new JPanel(new GridLayout(2, 1));
        topPanel.add(stationNameLabel);
        topPanel.add(amFMButton);

        add(topPanel, BorderLayout.NORTH);



        scrollButtonPanel = new JPanel(new GridLayout(amFMButtons.length, 1));
        String[] amStationNames = sc.getAMStationNames();

        for (int i = 0; i < amFMButtons.length; i++) {
                amFMButtons[i] = new JButton(amStationNames[i]);
                amFMButtons[i].addActionListener(sc);
                JPanel buttonPanel = new JPanel();
                buttonPanel.add(amFMButtons[i]);
                scrollButtonPanel.add(amFMButtons[i]);
        }

        JPanel scrollPanel = new JPanel(new BorderLayout());
        scrollPane = new JScrollPane();
        scrollPane.setPreferredSize(new Dimension(200, 100)); // control its size
        //scrollPanel.add(amFMButtons[, BorderLayout.CENTER);

        scrollPane.setViewportView(scrollButtonPanel);
        scrollPanel.add(scrollPane, BorderLayout.NORTH);
        add(scrollPanel, BorderLayout.CENTER);


        stationLabel = new JLabel("No Station Selected", JLabel.CENTER);
        JButton config = new JButton("Configuration");
        config.addActionListener(sc);

        JPanel bottomPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        bottomPanel.add(stationLabel);
        bottomPanel.add(config);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    public void setAmFMButton(JButton amFMButton)
    {
        this.amFMButton = amFMButton;
    }

    public JButton getAmFMButton()
    {
        return amFMButton;
    }

    public void setStationLabel(JLabel stationLabel)
        {
            this.stationLabel = stationLabel;

        }

    public void updateStationButtons(String[] stationNames, StationControl sc) {
        scrollButtonPanel.removeAll(); // clear old buttons

        for (int i = 0; i < stationNames.length; i++) {
            JButton b = new JButton(stationNames[i]);
            b.addActionListener(sc);
            scrollButtonPanel.add(b);
        }

        // Refresh display
        scrollButtonPanel.revalidate();
        scrollButtonPanel.repaint();
    }






}
