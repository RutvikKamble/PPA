import javax.swing.*;
import java.awt.event.*;

class MarvellousListener implements ActionListener
{
    public void actionPerformed(ActionEvent aboj)
    {
        System.out.println("Button Clicked.....");
    }
}

public class EventHandlingSeparateClassX
{
    public static void main(String[] args)
    {
        JFrame fobj = new JFrame("PPA");
        JButton bobj = new JButton("Ok");

        bobj.setBounds(100,100,150,50);

        MarvellousListener mobj = new MarvellousListener();
        bobj.addActionListener(mobj);

        fobj.add(bobj);

        fobj.setSize(400,300);

        fobj.setLayout(null);
        fobj.setVisible(true);

        fobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}