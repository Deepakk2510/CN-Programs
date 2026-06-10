import java.io.*;
import java.net.*;

public class UDPDNSClient {

    public static void main(String args[])
            throws Exception {

        BufferedReader br =
                new BufferedReader(
                        new InputStreamReader(System.in));

        DatagramSocket client =
                new DatagramSocket();

        InetAddress ip =
                InetAddress.getLocalHost();

        byte[] sendData;
        byte[] receiveData =
                new byte[1024];

        System.out.print(
                "Enter Hostname: "
        );

        String host = br.readLine();

        sendData = host.getBytes();

        DatagramPacket sendPacket =
                new DatagramPacket(
                        sendData,
                        sendData.length,
                        ip,
                        1362
                );

        client.send(sendPacket);

        DatagramPacket receivePacket =
                new DatagramPacket(
                        receiveData,
                        receiveData.length
                );

        client.receive(receivePacket);

        String result =
                new String(
                        receivePacket.getData()
                );

        System.out.println(
                "IP Address: "
                + result.trim()
        );

        client.close();
    }
}