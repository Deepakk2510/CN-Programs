import java.io.*;
import java.net.*;

public class PingServer {

    public static void main(String args[]) throws Exception {

        ServerSocket server =
                new ServerSocket(5555);

        System.out.println("Ping Server Running...");

        Socket socket = server.accept();

        int count = 0;

        while (count < 4) {

            DataInputStream in =
                    new DataInputStream(
                            socket.getInputStream());

            PrintStream out =
                    new PrintStream(
                            socket.getOutputStream());

            String msg = in.readLine();

            out.println(
                    "Reply from "
                    + InetAddress.getLocalHost()
                    + " Length="
                    + msg.length()
            );

            count++;
        }

        socket.close();
        server.close();
    }
}