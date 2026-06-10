import java.net.*;

public class TraceRoute {

    public static void main(String args[]) {

        try {

            String host = "google.com";

            InetAddress address =
                    InetAddress.getByName(host);

            System.out.println(
                    "Tracing route to "
                    + host
            );

            System.out.println(
                    "IP Address: "
                    + address.getHostAddress()
            );

            for (int ttl = 1; ttl <= 5; ttl++) {

                System.out.println(
                        "Hop " + ttl
                        + " -> Router " + ttl
                );
            }

            System.out.println("Trace Complete");

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}