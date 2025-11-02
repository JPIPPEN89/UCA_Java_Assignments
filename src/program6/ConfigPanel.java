package program6;

import javax.swing.*;
import java.awt.*;

public class ConfigPanel extends JPanel
{
    private JTextField bandField;
    private JTextField coverLettersField;
    private JTextField cityField;

    public ConfigPanel(ConfigControl cc)
    {

        setLayout(new BorderLayout(10, 10));

        // Create a grid for labels and fields
        JPanel grid = new JPanel(new GridLayout(3, 2, 5, 5));

        grid.add(new JLabel("Band:"));
        bandField = new JTextField(15);
        grid.add(bandField);

        grid.add(new JLabel("Cover Letters:"));
        coverLettersField = new JTextField(15);
        grid.add(coverLettersField);

        grid.add(new JLabel("City:"));
        cityField = new JTextField(15);
        grid.add(cityField);

        // Buttons
        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(cc);
        JButton channelsButton = new JButton("Channels");
        channelsButton.addActionListener(cc);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(submitButton);
        buttonPanel.add(channelsButton);

        add(grid, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    public String getBandText() { return bandField.getText(); }
    public String getCoverLettersText() { return coverLettersField.getText(); }
    public String getCityText() { return cityField.getText(); }

    public void clearFields() {
        bandField.setText("");
        coverLettersField.setText("");
        cityField.setText("");
    }


}


