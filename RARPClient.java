import java.io.*;
import java.net.*;

public class RARPClient {

    public static void main(String args[]) {

        try {

            DatagramSocket client =
                    new DatagramSocket();

            InetAddress ip =
                    InetAddress.getByName("127.0.0.1");

            byte[] sendData = new byte[1024];
            byte[] receiveData = new byte[1024];

            BufferedReader br =
                    new BufferedReader(
                            new InputStreamReader(System.in));

            System.out.print("Enter MAC Address: ");

            String mac = br.readLine();

            sendData = mac.getBytes();

            DatagramPacket sendPacket =
                    new DatagramPacket(
                            sendData,
                            sendData.length,
                            ip,
                            1309
                    );

            client.send(sendPacket);

            DatagramPacket receivePacket =
                    new DatagramPacket(
                            receiveData,
                            receiveData.length
                    );

            client.receive(receivePacket);

            String response =
                    new String(receivePacket.getData());

            System.out.println("IP Address: "
                    + response.trim());

            client.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}