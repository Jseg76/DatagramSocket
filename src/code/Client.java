package code;
//10.218.144.16

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collections;

public class Client extends JFrame implements KeyListener {
    InetAddress addr;
    int port, frameWidth, frameHeight;
    int FPS = 60;
    DatagramSocket socket = new DatagramSocket();
    GPanel panel;
    Player player, p;
    ArrayList<Character> keys = new ArrayList<>();

    public Client(int port, InetAddress addr) throws Exception {
        this.port = port; this.addr = addr;

        panel = new GPanel(this);
        addKeyListener(this);
        getContentPane().add(panel);

        frameWidth = 800; frameHeight = 600;
        setSize(frameWidth, frameHeight);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        this.player = new Player(200, 400, 50, 50, Color.BLUE);

        new Thread(() -> {
            double delta = 0;
            double drawTime = 1000000000d/FPS;
            long currentTime;
            long lastTime = System.nanoTime();
            while (true) {
                currentTime = System.nanoTime();
                delta += (currentTime - lastTime) / drawTime;
                lastTime = currentTime;
                if (delta >= 1) {
                    this.player.move(keys);
                    this.panel.repaint();
                    delta--;
                }
            }
        }).start();

        while (true) {
            try {
                send(this.player);
                this.p = receive();
            }
            catch (Exception _) {
            }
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

    public Player getPlayer() {
        return this.player;
    }
    public Player getP() {
        return this.p;
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        keys.add(e.getKeyChar());
    }

    @Override
    public void keyReleased(KeyEvent e) {this.keys.removeAll(Collections.singleton(e.getKeyChar()));}

    public static class GPanel extends JPanel {
        Client client;
        Player player, p;
        public GPanel(Client client) {
            this.client = client;
        }
        @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            player = client.getPlayer();
            g.setColor(player.color);
            g.fillRect((int)(player.x+.5), (int)(player.y+.5), player.width, player.height);
            if (player.user != null) {
                Font font = new Font("Waseem", Font.PLAIN, 30);
                FontMetrics metrics = g.getFontMetrics(font);
                g.setFont(font);
                g.drawString(player.user, (int) ((player.x+(player.width/2d))-(metrics.stringWidth(player.user)/2d)), (int)(player.y-9.5));
            }

            p = client.getP();
            if (p != null) {
                g.setColor(p.color);
                g.fillRect((int) (p.x + .5), (int) (p.y + .5), p.width, p.height);
            }
        }
    }

    static void main() throws Exception {
        Client client = new Client(8888, InetAddress.getByName("10.218.144.16"));
    }
}
