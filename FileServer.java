import java.io.*;
import java.net.*;

public class FileServer {

    public static void main(String args[]) {

        try {

            ServerSocket server =
                    new ServerSocket(139);

            System.out.println(
                    "File Server Running..."
            );

            Socket socket =
                    server.accept();

            DataInputStream in =
                    new DataInputStream(
                            socket.getInputStream());

            DataOutputStream out =
                    new DataOutputStream(
                            socket.getOutputStream());

            String fileName =
                    in.readLine();

            FileReader file =
                    new FileReader(fileName);

            BufferedReader br =
                    new BufferedReader(file);

            String line;

            while ((line = br.readLine()) != null) {

                out.writeBytes(line + "\n");
            }

            out.writeBytes("-1\n");

            br.close();
            socket.close();
            server.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}