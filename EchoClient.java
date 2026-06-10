import java.io.*;
import java.net.*;

public class EchoClient {

    public static void main(String args[]) throws Exception {

        Socket socket =
                new Socket("127.0.0.1", 5678);

        DataInputStream userInput =
                new DataInputStream(System.in);

        DataInputStream in =
                new DataInputStream(
                        socket.getInputStream());

        DataOutputStream out =
                new DataOutputStream(
                        socket.getOutputStream());

        while (true) {

            System.out.print("Enter Message: ");

            String msg = userInput.readLine();

            out.writeBytes(msg + "\n");

            String echoed = in.readLine();

            System.out.println(
                    "Echoed Message: "
                    + echoed
            );
        }
    }
}