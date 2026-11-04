import javax.swing.*;

class ServerFrame
{
    public ServerFrame(String title, int height, int width)
    {
        JLabel Userlabel;
        JTextField tobj;
        JButton bobj;


        fobj = new JFrame(title);

        JFrame fobj = new JFrame("Server");

        Userlabel = new JLabel("Enter Message for Client");
        setBounds.Userlabel(70,70,150,30);
        
        tobj = new JTextField("Enter Message for Client");
        setBounds.tobj(70,150,150,30);

        bobj = new JButton("Enter Message for Client");
        setBounds.bobj(70,70,150,30);
        
        fobj.setLayout(null);
        setSize(width,height);
        fobj.setVisible(true);
        fobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }
}

class ChatServerGUI
{
    public static void main(String A[])
    {
        ServerFrame sobj = new ServerFrame("Server",400,300);

    }
}