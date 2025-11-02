package program5;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RadioButton extends JFrame
{

    private String[] names = {"Bird", "Pig", "Cat", "Dog", "Rabbit"};
    protected JLabel imageLabel = new JLabel(new ImageIcon("./program5/Bird.gif"));
    protected JLabel counterLabel = new JLabel(" ");
    protected JRadioButton[] buttons = new JRadioButton[names.length];

    private int[] counter = new int[names.length];


    RadioButton()
    {

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Radio Button");

        JPanel panel = new JPanel();
        JPanel grid = new JPanel(new GridLayout(5, 1));
        ButtonGroup buttonGroup = new ButtonGroup();


        for (int i = 0; i < names.length; i++)
        {
            this.buttons[i] = new JRadioButton(this.names[i]);
            buttons[i].addActionListener((new MyActionHandler()));

            buttonGroup.add(buttons[i]);
            grid.add(buttons[i]);

        }

        panel.add(imageLabel);
        panel.add(grid);
        panel.add(counterLabel);


        this.add(panel, BorderLayout.CENTER);

        this.pack();
        this.setVisible(true);


    }

    class MyActionHandler implements ActionListener {
        public void actionPerformed(ActionEvent e)
        {
            JRadioButton source = (JRadioButton) e.getSource();

            for (int i = 0;i < buttons.length;i++)
            {
                if (buttons[i] == source)
                {
                    imageLabel.setIcon(new ImageIcon("program5/" + names[i]+".gif"));
                    counter[i]++;

                    counterLabel.setText(names[i] + " button  clicked " + counter[i]);

                    RadioButton.this.pack();
                }
            }
        }
    }

    public static void main(String[] args)
    {
        RadioButton radioButton = new RadioButton();
    }


    public JLabel getImage()
    {
        return this.imageLabel;
    }


    public JLabel getLabel()
    {
        return this.counterLabel;
    }


    public JRadioButton getRadioButtonAt(int index)
    {
        return this.buttons[index];
    }

}
