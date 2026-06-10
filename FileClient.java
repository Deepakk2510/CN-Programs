import java.io.*;
import java.net.*;

public class FileClient {

    public static void main(String args[]) {

        try {

            BufferedReader userInput =
                    new BufferedReader(
                            new InputStreamReader(System.in));

            Socket socket =
                    new Socket("127.0.0.1", 139);

            DataInputStream in =
                    new DataInputStream(
                            socket.getInputStream());

            DataOutputStream out =
                    new DataOutputStream(
                            socket.getOutputStream());

            System.out.print(
                    "Enter file name: "
            );

            String fileName =
                    userInput.readLine();

            out.writeBytes(fileName + "\n");

            System.out.print(
                    "Enter new file name: "
            );

            String newFile =
                    userInput.readLine();

            FileWriter fw =
                    new FileWriter(newFile);

            while (true) {

                String line =
                        in.readLine();

                if (line.equals("-1"))
                    break;

                System.out.println(line);

                fw.write(line + "\n");
            }

            fw.close();
            socket.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}