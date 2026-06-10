import java.io.*;
import java.net.*;

public class RPCClient {

    public static void main(String args[]) {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new InputStreamReader(System.in));

            Socket socket =
                    new Socket("127.0.0.1", 139);

            DataOutputStream out =
                    new DataOutputStream(
                            socket.getOutputStream());

            System.out.print("Enter Command: ");

            String command = br.readLine();

            out.writeBytes(command + '\n');

            System.out.println("Command Sent");

            socket.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}