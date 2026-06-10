import java.io.*;
import java.net.*;

public class RARPServer {

    public static void main(String args[]) {

        try {

            DatagramSocket server =
                    new DatagramSocket(1309);

            System.out.println("RARP Server Running...");

            byte[] sendData = new byte[1024];
            byte[] receiveData = new byte[1024];

            DatagramPacket receivePacket =
                    new DatagramPacket(
                            receiveData,
                            receiveData.length
                    );

            server.receive(receivePacket);

            String mac =
                    new String(receivePacket.getData()).trim();

            InetAddress ip =
                    receivePacket.getAddress();

            int port =
                    receivePacket.getPort();

            String[] ipAddress = {
                    "165.165.80.80",
                    "165.165.79.1"
            };

            String[] macAddress = {
                    "6A:08:AA:C2",
                    "8A:BC:E3:FA"
            };

            for (int i = 0; i < macAddress.length; i++) {

                if (mac.equals(macAddress[i])) {

                    sendData =
                            ipAddress[i].getBytes();

                    DatagramPacket sendPacket =
                            new DatagramPacket(
                                    sendData,
                                    sendData.length,
                                    ip,
                                    port
                            );

                    server.send(sendPacket);

                    break;
                }
            }

            server.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}