import java.io.*;
import java.net.*;

public class UDPDNSServer {

    static int indexOf(String arr[], String str) {

        str = str.trim();

        for (int i = 0; i < arr.length; i++) {

            if (arr[i].equals(str))
                return i;
        }

        return -1;
    }

    public static void main(String args[])
            throws Exception {

        String hosts[] = {
                "google.com",
                "gmail.com",
                "facebook.com"
        };

        String ips[] = {
                "142.250.182.14",
                "142.250.183.5",
                "157.240.23.35"
        };

        DatagramSocket server =
                new DatagramSocket(1362);

        System.out.println(
                "DNS Server Running..."
        );

        while (true) {

            byte[] receiveData =
                    new byte[1024];

            byte[] sendData;

            DatagramPacket receivePacket =
                    new DatagramPacket(
                            receiveData,
                            receiveData.length
                    );

            server.receive(receivePacket);

            String host =
                    new String(
                            receivePacket.getData()
                    ).trim();

            InetAddress ip =
                    receivePacket.getAddress();

            int port =
                    receivePacket.getPort();

            String result;

            if (indexOf(hosts, host) != -1)
                result =
                        ips[indexOf(hosts, host)];
            else
                result = "Host Not Found";

            sendData = result.getBytes();

            DatagramPacket sendPacket =
                    new DatagramPacket(
                            sendData,
                            sendData.length,
                            ip,
                            port
                    );

            server.send(sendPacket);
        }
    }
}