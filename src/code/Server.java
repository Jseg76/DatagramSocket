//192.168.68.61
//10.218.144.16

package code;

import java.net.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Server {
    int port;
    String host;
    DatagramSocket socket;
    Map<String, InetAddress> addrs = new ConcurrentHashMap<>();
    Map<String, Integer> ports = new ConcurrentHashMap<>();

    public Server(int port, String host) throws SocketException {
        this.port = port;
        this.host = host;
        socket = new DatagramSocket(port);
        System.out.print("running on: "+host);
    }

    public void run() throws Exception {
        byte[] b = new byte[4096];
        while (true) {
            DatagramPacket packet = new DatagramPacket(b, b.length);
            socket.receive(packet);
            String key = packet.getAddress().getHostAddress()+":"+packet.getPort();
            addrs.put(key, packet.getAddress());
            ports.put(key, packet.getPort());
            Player player = Player.toPlayer(packet.getData());
            send(key, player);
        }
    }

    public void send(String senderKey, Player p) throws Exception {
        for (String key : addrs.keySet()) {
            if (!key.equals(senderKey)) {
                byte[] data = p.getBytes();
                DatagramPacket packet = new DatagramPacket(data, data.length, addrs.get(key), ports.get(key));
                socket.send(packet);
            }
        }
    }

    static void main() throws Exception {
        Server server = new Server(8888, "192.168.68.61");
        server.run();
    }
}
