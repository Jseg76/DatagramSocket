package code;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Client {
    InetAddress addr = InetAddress.getByName("localhost");
    DatagramSocket socket = new DatagramSocket();
    public Client() throws Exception {
        byte[] msg = "hello".getBytes();
        DatagramPacket packet = new DatagramPacket(msg, msg.length, addr, 8888);
        socket.send(packet);

        byte[] b = new byte[1024];
        DatagramPacket rp = new DatagramPacket(b, b.length);
        socket.receive(rp);
        System.out.println(new String(rp.getData(), 0, rp.getLength()));
    }

    static void main() throws Exception {
        Client client = new Client();
    }
}
