import java.io.*;
import java.net.*;

class Receiver {
    static String dec(String s, int k) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c))
                sb.append((char) ('A' + (c - 'A' - k + 26) % 26));
            else if (Character.isLowerCase(c))
                sb.append((char) ('a' + (c - 'a' - k + 26) % 26));
            else
                sb.append(c);
        }
        return sb.toString();
    }

    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(12000);
        System.out.println("Waiting for sender...");

        Socket s = ss.accept();
        DataInputStream in = new DataInputStream(s.getInputStream());

        int key = in.readInt();
        String cipher = in.readUTF();

        System.out.println("Received Cipher = " + cipher);

        String plain = dec(cipher, key);
        System.out.println("Decrypted Text = " + plain);

        s.close();
        ss.close();
    }
}