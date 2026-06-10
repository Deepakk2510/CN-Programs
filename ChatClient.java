import java.io.*;
import java.net.*;

public class ChatClient {

    public static void main(String args[]) throws Exception {

        Socket socket =
                new Socket("127.0.0.1", 1234);

        DataInputStream userInput =
                new DataInputStream(System.in);

        DataInputStream in =
                new DataInputStream(
                        socket.getInputStream());

        DataOutputStream out =
                new DataOutputStream(
                        socket.getOutputStream());

        while (true) {

            System.out.print(
                    "Client Message: "
            );

            String msg =
                    userInput.readLine();

            out.writeBytes(msg + "\n");

            String reply =
                    in.readLine();

            System.out.println(
                    "Server: "
                    + reply
            );
        }
    }
}