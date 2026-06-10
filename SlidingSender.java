import java.net.*;
import java.io.*;

public class SlidingSender {

    public static void main(String args[]) throws Exception {

        ServerSocket server = new ServerSocket(3000);

        System.out.println("Waiting for receiver...");

        Socket socket = server.accept();

        System.out.println("Receiver connected.");

        DataInputStream input =
                new DataInputStream(System.in);

        DataInputStream in =
                new DataInputStream(socket.getInputStream());

        PrintStream out =
                new PrintStream(socket.getOutputStream());

        String buffer[] = new String[8];

        int sws = 8;
        int sptr = 0;

        int nf, ack;
        String choice;

        do {

            System.out.print("Enter number of frames: ");

            nf = Integer.parseInt(input.readLine());

            out.println(nf);

            if (nf <= sws - 1) {

                System.out.println("Enter " + nf + " frames:");

                for (int i = 0; i < nf; i++) {

                    buffer[sptr] = input.readLine();

                    out.println(buffer[sptr]);

                    sptr = (sptr + 1) % 8;
                }

                sws -= nf;

                System.out.println("Waiting for ACK...");

                ack = Integer.parseInt(in.readLine());

                System.out.println("Acknowledgment received for "
                        + ack + " frames");

                sws += nf;
            }

            else {

                System.out.println("Frames exceed window size");
                break;
            }

            System.out.print("Send more frames? (yes/no): ");

            choice = input.readLine();

            out.println(choice);

        } while (choice.equals("yes"));

        socket.close();
        server.close();
    }
}