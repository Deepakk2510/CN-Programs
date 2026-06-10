import java.io.*;
import java.net.*;

public class RPCServer {

    public static void main(String args[]) {

        try {

            ServerSocket server =
                    new ServerSocket(139);

            System.out.println("RPC Server Running...");

            while (true) {

                Socket socket = server.accept();

                DataInputStream in =
                        new DataInputStream(
                                socket.getInputStream());

                String command =
                        in.readLine();

                System.out.println(
                        "Command Received: "
                        + command
                );

                Runtime runtime =
                        Runtime.getRuntime();

                runtime.exec(command);

                System.out.println(
                        "Command Executed"
                );

                socket.close();
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}