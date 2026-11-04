import javax.swing.*;
import java.awt.event.*;

public class EventHandling1
{
    public static void main(String[] args)
    {
        JFrame fobj = new JFrame("PPA");

        JButton bobj = new JButton("Ok");

        fobj.setSize(400,300);
        fobj.add(bobj);

        bobj.setBounds(100,100,150,50);
        
        bobj.addActionListener( new ActionListener()
        {
            public void actionPerformed(ActionEvent aboj)
            {
                System.out.println("Button Clicked.....");
            }
        });

        fobj.setLayout(null);
        fobj.setVisible(true);

        fobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}