import java.net.*;
import java.io.*;
import java.util.Date;

public class UDPServer {

    public static void main(String args[]) throws Exception {

        DatagramSocket server =
                new DatagramSocket(1234);

        byte[] receiveData = new byte[1024];
        byte[] sendData;

        System.out.println("UDP Server Running...");

        DatagramPacket receivePacket =
                new DatagramPacket(receiveData,
                        receiveData.length);

        server.receive(receivePacket);

        InetAddress ip =
                receivePacket.getAddress();

        int port =
                receivePacket.getPort();

        Date date = new Date();

        String time = date.toString();

        sendData = time.getBytes();

        DatagramPacket sendPacket =
                new DatagramPacket(
                        sendData,
                        sendData.length,
                        ip,
                        port
                );

        server.send(sendPacket);

        server.close();
    }
}