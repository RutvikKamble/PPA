import javax.swing.*;
import java.awt.event.*;

//import javafx.scene.control.Label;

public class ArithmaticOperations implements ActionListener
{
    //Characteristics
    JFrame fobj;
    JLabel label1, label2, label3, restultlabel;
    JButton bobj1, bobj2, bobj3, bobj4,bobj5;
    JTextField tobj1, tobj2, tobj3;

    public ArithmaticOperations(String Title, int Width, int Height)
    {
        JFrame fobj = new JFrame(Title);

        label1 = new JLabel("First Number");
        label1.setBounds(50,50,100,30);

        tobj1 = new JTextField();
        tobj1.setBounds(160,50,100,30);

        label2 = new JLabel("Second Number");
        label2.setBounds(50,150,100,30);

        tobj2 = new JTextField();
        tobj2.setBounds(160,150,100,30);

        label3 = new JLabel("Buttons :");
        label3.setBounds(100,220,80,30);

        bobj1 = new JButton("+");
        bobj1.setBounds(200,220,50,30);

        bobj2 = new JButton("-");
        bobj2.setBounds(250,220,50,30);

        bobj3 = new JButton("/");
        bobj3.setBounds(300,220,50,30);

        bobj4 = new JButton("*");
        bobj4.setBounds(350,220,50,30);

        bobj5 = new JButton("Clear");
        bobj5.setBounds(300,290,100,40);

        restultlabel = new JLabel("Result");
        restultlabel.setBounds(100,290,100,40);

        tobj3 = new JTextField();
        tobj3.setBounds(170,290,70,40);

        fobj.add(label1);
        fobj.add(label2);
        fobj.add(label3);
        fobj.add(restultlabel);
        fobj.add(bobj1);
        fobj.add(bobj2);
        fobj.add(bobj3);
        fobj.add(bobj4);
        fobj.add(bobj5);
        fobj.add(tobj1);
        fobj.add(tobj2);
        fobj.add(tobj3);
        bobj1.addActionListener(this);
        bobj2.addActionListener(this);
        bobj3.addActionListener(this);
        bobj4.addActionListener(this);
        bobj5.addActionListener(this);

        fobj.setSize(Width,Height);
        fobj.setLayout(null);
        fobj.setVisible(true);
        fobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
    }
    public void actionPerformed(ActionEvent aboj)
    {
        double iDigit = 0.0;

        double no1 = Double.parseDouble(tobj1.getText());
        double no2 = Double.parseDouble(tobj2.getText());

        if(aboj.getSource() == bobj1)
        {
            iDigit = no1 + no2;
        }
        else if(aboj.getSource() == bobj2)
        {
            iDigit = no1 - no2;
        }
        else if(aboj.getSource() == bobj3)
        {
            iDigit = no1 / no2;
        }
        else if(aboj.getSource() == bobj4)
        {
            iDigit = no1 * no2;
        }
        else if(aboj.getSource() == bobj5)
        {
            tobj1.setText("");
            tobj2.setText("");
            restultlabel.setText("");
        }
    
        tobj3.setText(String.valueOf(iDigit));
    }    
}

class ArithmaticOperations
{
    public static void main(String args[])
    {
        ArithmaticOperations aobj = new ArithmaticOperations("Operations",500,400);
        
    }
}