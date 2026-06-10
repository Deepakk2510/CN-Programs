import java.net.*;
import java.io.*;

public class SlidingReceiver {

    public static void main(String args[]) throws Exception {

        Socket socket =
                new Socket(InetAddress.getLocalHost(), 3000);

        DataInputStream in =
                new DataInputStream(socket.getInputStream());

        PrintStream out =
                new PrintStream(socket.getOutputStream());

        int rws = 8;
        int rptr = -1;

        int nf;

        String buffer[] = new String[8];

        String choice;

        do {

            nf = Integer.parseInt(in.readLine());

            if (nf <= rws - 1) {

                for (int i = 0; i < nf; i++) {

                    rptr = (rptr + 1) % 8;

                    buffer[rptr] = in.readLine();

                    System.out.println("Received Frame "
                            + rptr + " : "
                            + buffer[rptr]);
                }

                rws -= nf;

                System.out.println("\nAcknowledgment sent\n");

                out.println(rptr + 1);

                rws += nf;
            }

            else {

                break;
            }

            choice = in.readLine();

        } while (choice.equals("yes"));

        socket.close();
    }
}