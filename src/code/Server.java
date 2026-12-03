package code;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class Server {
    int port;
    String host;
    DatagramSocket socket;

    public Server(int port, String host) throws SocketException {
        this.port = port;
        this.host = host;
        socket = new DatagramSocket(port);
    }
    public void run() throws Exception {
        byte[] b = new byte[1024];
        while (true) {
            DatagramPacket packet = new DatagramPacket(b, b.length);
            socket.receive(packet);
            System.out.println(new String(packet.getData(), 0, packet.getLength()));

            byte[] data = "hi".getBytes();
            DatagramPacket rp = new DatagramPacket(data, data.length, packet.getAddress(), packet.getPort());
            socket.send(rp);
        }
    }

    static void main() throws Exception {
        Server server = new Server(8888, "localhost");
        server.run();
    }
}
