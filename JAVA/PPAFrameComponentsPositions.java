import javax.swing.*;

public class PPAFrameComponentsPositions
{
    public static void main(String[] args)
    {
        JFrame fobj = new JFrame("PPA");
        JButton bobj = new JButton("Ok");

        fobj.setSize(400,300);

        bobj.setBounds(100,50,150,50);
        fobj.add(bobj);

        fobj.setLayout(null);
        fobj.setVisible(true);

        fobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}