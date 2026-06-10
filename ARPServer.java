import java.io.*;
import java.net.*;

public class ARPServer {

    public static void main(String args[]) {

        try {

            ServerSocket server =
                    new ServerSocket(139);

            System.out.println("ARP Server Running...");

            Socket socket = server.accept();

            DataInputStream in =
                    new DataInputStream(socket.getInputStream());

            DataOutputStream out =
                    new DataOutputStream(socket.getOutputStream());

            String ip = in.readLine();

            String[] ipAddress = {
                    "165.165.80.80",
                    "165.165.79.1"
            };

            String[] macAddress = {
                    "6A:08:AA:C2",
                    "8A:BC:E3:FA"
            };

            for (int i = 0; i < ipAddress.length; i++) {

                if (ip.equals(ipAddress[i])) {

                    out.writeBytes(macAddress[i] + '\n');
                    break;
                }
            }

            socket.close();
            server.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}