import java.io.*;
import java.net.*;

public class ChatServer {

    public static void main(String args[]) throws Exception {

        ServerSocket server =
                new ServerSocket(1234);

        System.out.println("Chat Server Running...");

        Socket socket = server.accept();

        DataInputStream in =
                new DataInputStream(
                        socket.getInputStream());

        DataInputStream userInput =
                new DataInputStream(System.in);

        DataOutputStream out =
                new DataOutputStream(
                        socket.getOutputStream());

        while (true) {

            String clientMsg =
                    in.readLine();

            System.out.println(
                    "Client: "
                    + clientMsg
            );

            System.out.print(
                    "Server Reply: "
            );

            String reply =
                    userInput.readLine();

            out.writeBytes(reply + "\n");
        }
    }
}