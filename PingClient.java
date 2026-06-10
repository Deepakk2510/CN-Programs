import java.io.*;
import java.net.*;

public class PingClient {

    public static void main(String args[]) throws Exception {

        Socket socket =
                new Socket("127.0.0.1", 5555);

        DataInputStream in =
                new DataInputStream(socket.getInputStream());

        PrintStream out =
                new PrintStream(socket.getOutputStream());

        int count = 0;

        while (count < 4) {

            long startTime =
                    System.currentTimeMillis();

            String message =
                    "Welcome to CN Lab";

            out.println(message);

            System.out.println(in.readLine());

            long endTime =
                    System.currentTimeMillis();

            System.out.println(
                    "Time = "
                    + (endTime - startTime)
                    + " ms\n"
            );

            count++;
        }

        socket.close();
    }
}