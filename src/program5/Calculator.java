package program5;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame
{
    private String[] calcNums1 = {"0", "1", "2", "+", "C"};
    private String[] calcNums2 = {"3", "4", "5", "-", "("};
    private String[] calcNums3 = {"6", "7", "8", "*", ")"};
    private String[] calcNums4 = {"9", "+/-", ".", "/", "="};

    protected JTextField input = new JTextField(15);
    protected StringBuilder display = new StringBuilder();
    protected boolean isNewNum = true;
    protected String operand = "";
    protected boolean isParen = false;

    protected JButton[] buttons = new JButton[20];

    protected double current = 0;
    protected double sum = 0;

    Calculator()
    {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Calculator");

        input.setEditable(false);
        input.setText("0");


        JPanel inputPanel = new JPanel();
        inputPanel.add(input);

        JPanel row1 = new JPanel();
        JPanel row2 = new JPanel();
        JPanel row3 = new JPanel();
        JPanel row4 = new JPanel();
        JPanel gridLayout = new JPanel(new GridLayout(5, 1));
        int j = 0;
        for (int i = 0; i < calcNums1.length; i++)
        {
            JButton button = new JButton(calcNums1[i]);
            button.addActionListener(new AddButtonListener());
            row1.add(button);
            buttons[j] = button;
            j++;

            JButton button2 = new JButton(calcNums2[i]);
            button2.addActionListener(new AddButtonListener());
            row2.add(button2);
            buttons[j] = button2;
            j++;

            JButton button3 = new JButton(calcNums3[i]);
            button3.addActionListener(new AddButtonListener());
            row3.add(button3);
            buttons[j] = button3;
            j++;

            JButton button4 = new JButton(calcNums4[i]);
            button4.addActionListener(new AddButtonListener());
            row4.add(button4);
            buttons[j] = button4;
            j++;
        }

        gridLayout.add(inputPanel);
        gridLayout.add(row1);
        gridLayout.add(row2);
        gridLayout.add(row3);
        gridLayout.add(row4);

        //this.add(input,BorderLayout.NORTH);
        this.add(gridLayout, BorderLayout.SOUTH);

        //this.pack();
        this.setSize(400, 250);
        this.setVisible(true);


    }

    class AddButtonListener implements ActionListener
    {
        //boolean startNewNumber = false;


        public void actionPerformed(ActionEvent e)
        {

            JButton button = (JButton) e.getSource();

            String num = button.getText();
            if (num.equals("C"))
            {
                display = new StringBuilder();
                input.setText("0");
                current = 0;
                sum = 0;
                operand = "";
                isParen = false;
                isNewNum = true;
                return;

            }
            if (isParen) {
                if (num.equals("=")) {
                    parenParse();
                    display.setLength(0);
                    display.append(sum);
                    input.setText(display.toString());
                    isParen = false;
                    isNewNum = true;
                    operand = "";
                    return;
                }
                else
                {
                    display.append(button.getText());
                    input.setText(display.toString());
                    return;
                }
            }
        //if (!isNewNum)
        //{
            if (num.equals("("))
            {
                isParen = true;
                display.setLength(0);
                display.append("(");
                input.setText(display.toString());
                return;

            } else if (num.equals("+"))
            {
                resetGUI("+");
                isNewNum = true;

            } else if (num.equals("-"))
            {
                resetGUI("-");
                isNewNum = true;
            } else if (num.equals("*"))
            {
                resetGUI("*");
                isNewNum = true;
            } else if (num.equals("/"))
            {
                resetGUI("/");
                isNewNum = true;
            } else if (num.equals("="))
            {

                if (operand.equals("+")||operand.equals("-")||operand.equals("*")||operand.equals("/"))
                {
                    //resetGUI(operand);
                    operandExecution(input.getText());
                    isNewNum = true;
                }

                //sum = Double.parseDouble(input.getText());
                display = new StringBuilder();
                display.append(sum);
                input.setText(display.toString());
                operand = "";

                isNewNum = true;


            } else if (num.equals("+/-"))
            {
                if (sum == 0){
                    sum = Double.parseDouble(input.getText());

                }
                sum *= -1;
                isNewNum = true;
                display.delete(0, display.length());
                display.append(sum);
            }
        //}
            else
            {



                if (isNewNum) {
                    display.setLength(0);
                    isNewNum = false;
                }


                    display.append(num);

            }


                input.setText(display.toString());


            }





            protected void resetGUI (String op)
            {
                if (operand.isEmpty())
                {
                    current = Double.parseDouble(input.getText());
                    sum = current;
                    display = new StringBuilder();
                    display.append(sum);
                    operand = op;
                    input.setText(display.toString());
                    current = 0;
                    isNewNum = true;

                } else if (!operand.isEmpty())
                {
                    if (isNewNum) {
                        operand = op;
                        return;
                    }
                    operandExecution(input.getText());
                    display = new StringBuilder();
                    display.append(sum);
                    input.setText(display.toString());
                    operand = op;
                    isNewNum = true;
                }
            }

            private void operandExecution (String str)
            {
                switch (operand)
                {
                    case "+":
                    {
                        current = Double.parseDouble(str);
                        sum += current;
                        current = 0;
                        operand = "";
                        break;
                    }
                    case "-":
                    {
                        current = Double.parseDouble(str);
                        sum -= current;
                        current = 0;
                        operand = "";
                        break;
                    }
                    case "*":
                    {
                        current = Double.parseDouble(str);
                        sum *= current;
                        current = 0;
                        operand = "";
                        break;
                    }
                    case "/":
                    {
                        current = Double.parseDouble(str);
                        sum /= current;
                        current = 0;
                        operand = "";
                        break;
                    }



                }

            }

            private void parenParse()
            {
                double outerSum = sum;
                String outerOp = operand;
                sum = 0; operand = "";
                String statement = input.getText();
                boolean closeParen = false;
                StringBuilder currLogic = new StringBuilder();
                char[] operators = {'+', '-', '*', '/'};
                boolean isOP = false;

                StringBuilder nums = new StringBuilder();
                String op = "";
                double currentTotal = 0;
                int last = 0;


                for (int i = 0; i < statement.length(); i++)
                {
                    if (statement.charAt(i) == ')')
                    {

                        currLogic.append(')');
                        closeParen = true;
                        for (int k = 0; k < currLogic.length(); k++) {
                            if (Character.isDigit(currLogic.charAt(k)) || currLogic.charAt(k) == '.')
                            {
                                nums.append(currLogic.charAt(k));
                                continue;
                            }
                            else if (nums.length() == 0 && !Character.isDigit(currLogic.charAt(k)))
                            {
                                for (char oper : operators)
                                {
                                    if (currLogic.charAt(k) == oper)
                                    {
                                        operand = Character.toString(oper);
                                    }
                                    isOP = true;
                                    continue;
                                }
                            }
                            else if (!isOP)
                            {
                                for (char oper : operators) {
                                     if(currLogic.charAt(k) == oper){
                                        operand = Character.toString(oper);
                                        if (sum == 0)
                                        {
                                            sum = Double.parseDouble(nums.toString());
                                        }
                                        else{
                                            currentTotal = Double.parseDouble(nums.toString());
                                        }
                                        nums.delete(0, nums.length());
                                        isOP = true;

                                    }
                                }
                            }
                            else if (isOP && currLogic.charAt(k) == ')') {
                                current = Double.parseDouble(nums.toString());
                                if (currentTotal != 0 && operand.equals("-")) {
                                    currentTotal -= current;
                                    operandExecution(Double.toString(currentTotal));
                                    currentTotal = 0;

                                }
                                else if (currentTotal != 0 && operand.equals("+")) {
                                    currentTotal += current;
                                    operandExecution(Double.toString(currentTotal));
                                    currentTotal = 0;

                                }
                                else if (currentTotal != 0 && operand.equals("*")) {
                                    currentTotal *= current;
                                    operandExecution(Double.toString(currentTotal));
                                    currentTotal = 0;

                                }
                                else if (currentTotal != 0 && operand.equals("/")) {
                                    currentTotal /= current;
                                    operandExecution(Double.toString(currentTotal));
                                    currentTotal = 0;
                                    //currLogic.delete(0, currLogic.length());

                                }
                                else
                                {
                                    operandExecution(nums.toString());

                                }
                                isOP = false;
                                nums.delete(0, nums.length());

                                currLogic.delete(0, currLogic.length());
                                //currLogic.append(sum);
                                nums.setLength(0);
                                isOP = false;
                                closeParen = false;


                                //statement = input.getText();

                                //i = -1;
                                //continue;

                            }
                            else if (i == statement.length() - 1)
                            {
                                display = new StringBuilder();
                                display.append(sum);
                                input.setText(display.toString());

                                isNewNum = true;
                                double inner = sum;
                                sum = outerSum;           // restore outside
                                operand = outerOp;
                                operandExecution(Double.toString(inner));
                                return;
                            }
                        }
                    }
                    else if (!closeParen && statement.charAt(i) != '(') {
                        currLogic.append(statement.charAt(i));
                    }

                }
            }

    }

    public static void main(String[] args)
    {
        new Calculator();
    }

    public JButton getButton(String label)
    {
        for (int i = 0; i < buttons.length; i++)
        {
            if (buttons[i].getText().equals(label))
            {
                return buttons[i];
            }
        }
        return null;
    }
    public JTextField getJTextField()
    {
        return input;
    }
}
