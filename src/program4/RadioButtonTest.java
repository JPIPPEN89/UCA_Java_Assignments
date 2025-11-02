package program4;

import javax.swing.*;
import java.awt.*;

public class RadioButtonTest extends JFrame
{
    JRadioButton[] radioButton = new JRadioButton[5];
    JCheckBox[] checkBox = new JCheckBox[5];
    JButton[] button =  new JButton[3];
    JLabel[] label = new JLabel[3];
    JTextField[] txt = new JTextField[3];
    String[] buttonNames = {"Bird","Pig","Cat","Dog","Rabbit"};
    JLabel imageHolder = new JLabel(new ImageIcon("program5/Bird.gif"));


    RadioButtonTest(String str)
    {

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle(str);

        JPanel panel1 = new JPanel(new GridLayout(buttonNames.length, 1));
        JPanel panel2 = new JPanel(new GridLayout(buttonNames.length, 1));

        ButtonGroup buttonGroup = new ButtonGroup();

        for (int i = 0; i < buttonNames.length; i++)
        {
             radioButton[i] = new JRadioButton(buttonNames[i]);
             checkBox[i] = new JCheckBox(buttonNames[i]);

             panel1.add(radioButton[i]);
             panel1.add(checkBox[i]);
             buttonGroup.add(radioButton[i]);

        }
        //JPanel panel4 = new JPanel();
        JPanel panel3 = new JPanel(new GridLayout(button.length, 3));
        for (int i = 0; i < button.length; i++)
        {
            button[i] = new JButton("Button " + i);
            label[i] = new JLabel("Label " + i);
            txt[i] = new JTextField("TextField", 16);

            JPanel panel4 = new JPanel();
            panel4.add(label[i]);
            panel4.add(button[i]);
            panel4.add(txt[i]);

            panel3.add(panel4);

        }

        JPanel graphic = new JPanel();
        JLabel label1 = new JLabel(new ImageIcon("program5/Bird.gif"));

        JPanel outer = new JPanel();

        outer.add(label1);
        outer.add(panel1);
        outer.add(panel2);

        this.add(panel3, BorderLayout.SOUTH);
        this.add(outer, BorderLayout.CENTER);

        this.pack();
        this.setVisible(true);


    }

    public static void main(String[] args)
    {
        RadioButtonTest radioButtonTest = new RadioButtonTest("Shalom");
    }

    public JCheckBox getCheckBoxAt(int index)
    {
        return this.checkBox[index];
    }

    public JRadioButton getRadioButtonAt(int index)
    {
    return this.radioButton[index];
    }

    public JButton getButtonAt(int index)
    {
        return this.button[index];
    }

    public JLabel getLabelAt(int index)
    {
        return this.label[index];
    }

    public JTextField getTextAt(int index)
    {
        return this.txt[index];
    }
    public JLabel getImage()
    {
        return this.imageHolder;
    }

}
