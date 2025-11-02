package program4;

import javax.swing.*;
import java.awt.*;

public class EmployeeForm extends JFrame
{
    protected String title;
    protected String[] labels;
    protected int[] no_of_columns;

    public EmployeeForm(String title, String[] labels, int[] no_of_columns)
    {
       this.title = title;
       this.labels = labels;
       this.no_of_columns = no_of_columns;

       //JFrame frame = new JFrame(this.title);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //this.setSize(500,400);

        JPanel subGetFlow = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JPanel tboxLblPanel = new JPanel(new GridLayout(labels.length, 2));

        //JPanel txtPanel = new JPanel(new GridLayout(no_of_columns.length, 1, 5, 5));


        for (int i = 0; i < labels.length; i++)
        {
            JPanel labelPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JPanel txtPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            //JPanel txtLblFlow =  new JPanel(new FlowLayout());

            labelPanel.add(new JLabel(labels[i]));
            txtPanel.add(new JTextField(no_of_columns[i]));



            tboxLblPanel.add(labelPanel);
            tboxLblPanel.add(txtPanel);
            //txtPanel.add(new JTextField(no_of_columns[i]));


        }


        JButton subButton = new JButton("Submit");
        JButton getButton = new JButton("Get");
        subGetFlow.add(subButton);
        subGetFlow.add(getButton);
        tboxLblPanel.add(subGetFlow);

        JMenuBar menuBar = new JMenuBar();
        JMenu file = new JMenu("Files");
        JMenu edit = new JMenu("Edit");
        JMenu search = new JMenu("Search");

        menuBar.add(file);
        menuBar.add(edit);
        menuBar.add(search);

        JMenuItem nu =  new JMenuItem("New");
        JMenuItem save = new JMenuItem("Save");
        JMenuItem exit = new JMenuItem("Exit");

        file.add(nu);
        file.add(save);
        file.add(exit);


        this.setJMenuBar(menuBar);
        this.add(tboxLblPanel, BorderLayout.CENTER);

        this.add(subGetFlow, BorderLayout.SOUTH);

        this.pack();
        this.setVisible(true);
    }
    public static void main(String[] args)
    {
        String[] labels = {"ID","Last Name","First Name","Phone",
                "Department Name", "Job Title"};

        int[] no_of_columns = new int[]{7,20,20,10,20,20};

        EmployeeForm employeeForm = new EmployeeForm("Employee Form",labels,no_of_columns);
    }
}
