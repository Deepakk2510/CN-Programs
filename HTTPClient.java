import java.net.*;
import java.io.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class HTTPClient {

    public static void main(String args[]) throws Exception {

        Socket socket =
                new Socket("localhost", 4000);

        System.out.println("Client Connected");

        BufferedImage image =
                ImageIO.read(
                        new File("sample.jpg")
                );

        ByteArrayOutputStream baos =
                new ByteArrayOutputStream();

        ImageIO.write(image, "jpg", baos);

        byte[] bytes = baos.toByteArray();

        OutputStream out =
                socket.getOutputStream();

        DataOutputStream dos =
                new DataOutputStream(out);

        dos.writeInt(bytes.length);

        dos.write(bytes);

        System.out.println("Image Sent Successfully");

        dos.close();
        out.close();
        socket.close();
    }
}