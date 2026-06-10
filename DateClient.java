import java.net.*;
import java.io.*;

public class DateClient {

    public static void main(String args[]) throws Exception {

        InetAddress ip =
                InetAddress.getLocalHost();

        Socket socket =
                new Socket(ip, 8020);

        DataInputStream in =
                new DataInputStream(socket.getInputStream());

        PrintStream out =
                new PrintStream(socket.getOutputStream());

        String date = in.readLine();

        System.out.println("Date from server: " + date);

        out.println(ip);

        in.close();
        out.close();

        socket.close();
    }
}