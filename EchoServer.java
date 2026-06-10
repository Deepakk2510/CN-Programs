import java.io.*;
import java.net.*;

public class EchoServer {

    public static void main(String args[]) throws Exception {

        ServerSocket server =
                new ServerSocket(5678);

        System.out.println("Echo Server Running...");

        Socket socket = server.accept();

        DataInputStream in =
                new DataInputStream(
                        socket.getInputStream());

        DataOutputStream out =
                new DataOutputStream(
                        socket.getOutputStream());

        while (true) {

            String msg = in.readLine();

            System.out.println(
                    "Client: " + msg
            );

            out.writeBytes(msg + "\n");
        }
    }
}