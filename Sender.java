import java.io.*;
import java.net.*;

public class Sender {

    public static void main(String[] args) throws Exception {

        Socket sender;
        ObjectOutputStream out;
        ObjectInputStream in;

        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        sender = new Socket("localhost", 2004);

        out = new ObjectOutputStream(sender.getOutputStream());
        out.flush();

        in = new ObjectInputStream(sender.getInputStream());

        String str = (String) in.readObject();

        System.out.println("Receiver: " + str);

        System.out.print("Enter data to send: ");

        String packet = br.readLine();

        int i = 0;
        int sequence = 0;

        while (i < packet.length()) {

            String msg = sequence + packet.substring(i, i + 1);

            out.writeObject(msg);

            System.out.println("Sent: " + msg);

            String ack = (String) in.readObject();

            System.out.println("ACK received: " + ack);

            sequence = (sequence == 0) ? 1 : 0;

            i++;
        }

        out.writeObject("end");

        sender.close();
    }
}