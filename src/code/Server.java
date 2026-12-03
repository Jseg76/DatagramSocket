package code;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.util.ArrayList;

public class Server {
    int port;
    String host;
    DatagramSocket socket;
//    ArrayList<Player> players = new ArrayList<>();
    ArrayList<SocketAddress> clients = new ArrayList<>();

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
            SocketAddress sender = packet.getSocketAddress();
            clients.add(sender);
            Player player = Player.toPlayer(packet.getData());
            System.out.println(player.x);

            send(sender, player);
        }
    }
    public void send(SocketAddress senderAddr, Player p) throws Exception {
        for (SocketAddress addr : clients) {
            if (!addr.equals(senderAddr)) {
                byte[] data = p.getBytes();
                DatagramPacket packet = new DatagramPacket(data, data.length, port);
                socket.send(packet);
            }
        }
    }

    static void main() throws Exception {
        Server server = new Server(8888, "10.218.144.16");
        server.run();
    }
}
