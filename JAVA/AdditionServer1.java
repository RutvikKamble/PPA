import java.util.*;
import java.io.*;
import java.net.*;

class AdditionServer1
{
    public static void main(String[] args) throws Exception
    {
        System.out.println("Server is running...");
        ServerSocket ssobj = new ServerSocket(2100);
        System.out.println("Server is Waiting at porton 2100");
        Socket sobj = ssobj.accept();
        System.out.println("Client request arrives and accepted by the server");
    }
}