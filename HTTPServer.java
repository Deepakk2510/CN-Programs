import java.net.*;
import java.io.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class HTTPServer {

    public static void main(String args[]) throws Exception {

        ServerSocket server =
                new ServerSocket(4000);

        System.out.println("Waiting for Client...");

        Socket socket = server.accept();

        System.out.println("Client Connected");

        InputStream in =
                socket.getInputStream();

        DataInputStream dis =
                new DataInputStream(in);

        int length = dis.readInt();

        byte[] data = new byte[length];

        dis.readFully(data);

        System.out.println(
                "Image Received: "
                + length / 1024
                + " KB"
        );

        ByteArrayInputStream bais =
                new ByteArrayInputStream(data);

        BufferedImage image =
                ImageIO.read(bais);

        File output =
                new File("received.jpg");

        ImageIO.write(image, "jpg", output);

        System.out.println(
                "Image Saved as received.jpg"
        );

        dis.close();
        in.close();

        socket.close();
        server.close();
    }
}