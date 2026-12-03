package code;
//10.218.144.16

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Client {
    InetAddress addr = InetAddress.getByName("10.218.144.16");
    int port;
    DatagramSocket socket = new DatagramSocket();
    public Client(int port) throws Exception {
        this.port = port;
        Player player = new Player(100, 200, 50, 50);

        send(player);
        Player p = receive();
        System.out.print(p.x);
    }
    public void send(Player p) throws Exception {
        byte[] data = p.getBytes();
        DatagramPacket packet = new DatagramPacket(data, data.length, addr, port);
        socket.send(packet);
    }
    public Player receive() throws Exception {
        byte[] b = new byte[1024];
        DatagramPacket rp = new DatagramPacket(b, b.length);
        socket.receive(rp);
        return Player.toPlayer(rp.getData());
    }

    static void main() throws Exception {
        Client client = new Client(8888);
    }
}
