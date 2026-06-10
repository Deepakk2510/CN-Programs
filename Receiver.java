import java.io.*;
import java.net.*;

public class Receiver {

    public static void main(String[] args) throws Exception {

        ServerSocket receiver;
        Socket connection;

        ObjectOutputStream out;
        ObjectInputStream in;

        receiver = new ServerSocket(2004);

        System.out.println("Waiting for connection...");

        connection = receiver.accept();

        System.out.println("Connection established");

        out = new ObjectOutputStream(connection.getOutputStream());
        out.flush();

        in = new ObjectInputStream(connection.getInputStream());

        out.writeObject("Connected");

        int sequence = 0;

        while (true) {

            String packet = (String) in.readObject();

            if (packet.equals("end"))
                break;

            System.out.println("Received: " + packet);

            out.writeObject(String.valueOf(sequence));

            sequence = (sequence == 0) ? 1 : 0;
        }

        connection.close();
        receiver.close();
    }
}