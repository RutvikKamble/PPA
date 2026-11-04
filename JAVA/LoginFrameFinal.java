import javax.swing.*;
import java.awt.event.*;

class MarvellousLogin implements ActionListener
{
    // Characteristics
    JFrame fobj;                    // Referance not object
    JButton bobj;
    JTextField tobj;
    JPasswordField pobj;
    JLabel Userlabel, Passlabel, Resultlabel;

    public MarvellousLogin(String title, int width, int height)
    {
        fobj = new JFrame(title);
        fobj.setSize(width,height);

        Userlabel = new JLabel("User Name");
        Userlabel.setBounds(50,50,100,30);

        tobj = new JTextField();
        tobj.setBounds(150,50,150,40);

        Passlabel = new JLabel("Passwird");
        Passlabel.setBounds(50,100,100,30);

        pobj = new JPasswordField();
        pobj.setBounds(150,50,150,40);

        Resultlabel = new JLabel("");
        Resultlabel.setBounds(150,150,100,40);

        

        fobj.add(bobj);
        bobj.addActionListener(this);
        fobj.add(tobj);
        fobj.add(pobj);
        fobj.add(Userlabel);
        fobj.add(Passlabel);
        fobj.add(Resultlabel);

        fobj.setLayout(null);
       //fobj.setSize(width,height);

        fobj.setVisible(true);
        fobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    //Username : Marvellous
    //Password : Marvellous@123

    public void actionPerformed(ActionEvent aobj)
    {
        String uname = tobj.getText();
        String pass = pobj.getText();

        if(uname.equals("Marvellous") && pass.equals("MArvellus@123"))
        {
            Resultlabel.setText("Login Successful...");
        }
        else
        {
            Resultlabel.setText("Login failed...");
        }
    }
}

class LoginFrameFinal
{
    public static void main(String[] args)
    {
        MarvellousLogin mobj = new MarvellousLogin("Login",500,300);
    }
}