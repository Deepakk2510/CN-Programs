import java.util.Scanner;

public class Subnet {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter IP Address: ");

        String ip = sc.nextLine();

        String splitIP[] = ip.split("\\.");

        String binaryIP = "";

        String splitBinary[] = new String[4];

        for (int i = 0; i < 4; i++) {

            splitBinary[i] =
                    appendZeros(
                            Integer.toBinaryString(
                                    Integer.parseInt(splitIP[i])
                            )
                    );

            binaryIP += splitBinary[i];
        }

        System.out.println(
                "Binary IP: "
                + binaryIP
        );

        System.out.print(
                "Enter number of addresses: "
        );

        int n = sc.nextInt();

        int bits =
                (int)Math.ceil(
                        Math.log(n) / Math.log(2)
                );

        System.out.println(
                "Bits required = "
                + bits
        );

        int subnetMask = 32 - bits;

        System.out.println(
                "Subnet Mask Bits = "
                + subnetMask
        );

        // FIRST ADDRESS

        int firstIP[] = new int[32];

        for (int i = 0; i < 32; i++) {

            firstIP[i] =
                    binaryIP.charAt(i) - '0';
        }

        for (int i = 31;
             i > 31 - bits;
             i--) {

            firstIP[i] &= 0;
        }

        String first[] =
                {"", "", "", ""};

        for (int i = 0; i < 32; i++) {

            first[i / 8] += firstIP[i];
        }

        System.out.print(
                "First Address = "
        );

        for (int i = 0; i < 4; i++) {

            System.out.print(
                    Integer.parseInt(first[i], 2)
            );

            if (i != 3)
                System.out.print(".");
        }

        System.out.println();

        // LAST ADDRESS

        int lastIP[] = new int[32];

        for (int i = 0; i < 32; i++) {

            lastIP[i] =
                    binaryIP.charAt(i) - '0';
        }

        for (int i = 31;
             i > 31 - bits;
             i--) {

            lastIP[i] |= 1;
        }

        String last[] =
                {"", "", "", ""};

        for (int i = 0; i < 32; i++) {

            last[i / 8] += lastIP[i];
        }

        System.out.print(
                "Last Address = "
        );

        for (int i = 0; i < 4; i++) {

            System.out.print(
                    Integer.parseInt(last[i], 2)
            );

            if (i != 3)
                System.out.print(".");
        }

        System.out.println();
    }

    static String appendZeros(String s) {

        String temp = "00000000";

        return temp.substring(s.length()) + s;
    }
}