package code;
//10.218.144.16

import javax.swing.*;
import java.awt.*;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Client extends JFrame {
    InetAddress addr;
    int port, frameWidth, frameHeight;
    DatagramSocket socket = new DatagramSocket();
    Gpanel panel;

    public Client(int port, InetAddress addr) throws Exception {
        this.port = port; this.addr = addr;

        panel = new Gpanel();
        getContentPane().add(panel);

        frameWidth = 800; frameHeight = 600;
        setSize(frameWidth, frameHeight);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        Player player = new Player(100, 200, 50, 50);
        while (true) {
            try {
                send(player);
                Player p = receive();
            }
            catch (Exception e) {}

        }
    }
    public void send(Player p) throws Exception {
        byte[] data = p.getBytes();
        DatagramPacket packet = new DatagramPacket(data, data.length, addr, port);
        socket.send(packet);
    }
    public Player receive() throws Exception {
        byte[] b = new byte[4096];
        DatagramPacket rp = new DatagramPacket(b, b.length);
        socket.receive(rp);
        return Player.toPlayer(rp.getData());
    }
    public static class Gpanel extends JPanel {
        @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);
        }
    }

    static void main() throws Exception {
        Client client = new Client(8888, InetAddress.getByName("10.218.144.16"));
    }
}
