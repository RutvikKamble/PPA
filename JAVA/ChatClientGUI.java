import javax.swing.*;

class ClientFrame
{
    public ClientFrame()
    {
        JFrame fobj = new JFrame("Client");
        fobj.setSize(400,300);
        fobj.setVisible(true);
        fobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }
}

class ChatClientGUI
{
    public static void main(String A[])
    {
        ClientFrame sobj = new ClientFrame();

    }
}