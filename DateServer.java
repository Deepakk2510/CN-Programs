import java.net.*;
import java.io.*;
import java.util.Date;

public class DateServer {

    public static void main(String args[]) throws Exception {

        ServerSocket server =
                new ServerSocket(8020);

        System.out.println("Server Waiting...");

        Socket socket = server.accept();

        System.out.println("Client Connected");

        PrintStream out =
                new PrintStream(socket.getOutputStream());

        DataInputStream in =
                new DataInputStream(socket.getInputStream());

        Date date = new Date();

        out.println(date);

        String clientIP = in.readLine();

        System.out.println("Client Address: " + clientIP);

        out.close();
        in.close();

        socket.close();
        server.close();
    }
}