import java.net.*;
import java.io.*;

public class UDPClient {

    public static void main(String args[]) throws Exception {

        DatagramSocket client =
                new DatagramSocket();

        InetAddress ip =
                InetAddress.getByName("localhost");

        byte[] sendData = "Hello".getBytes();

        byte[] receiveData =
                new byte[1024];

        DatagramPacket sendPacket =
                new DatagramPacket(
                        sendData,
                        sendData.length,
                        ip,
                        1234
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

        System.out.println("Server Time: "
                + response.trim());

        client.close();
    }
}