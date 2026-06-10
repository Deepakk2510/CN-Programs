import java.io.*;
import java.net.*;

public class ARPClient {

    public static void main(String args[]) {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new InputStreamReader(System.in));

            Socket socket =
                    new Socket("127.0.0.1", 139);

            DataInputStream in =
                    new DataInputStream(socket.getInputStream());

            DataOutputStream out =
                    new DataOutputStream(socket.getOutputStream());

            System.out.print("Enter IP Address: ");

            String ip = br.readLine();

            out.writeBytes(ip + '\n');

            String mac = in.readLine();

            System.out.println("MAC Address: " + mac);

            socket.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}