package code;

import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class Player implements Serializable {
    double x, y;
    double velX = 0; double velY = 0;
    double friction = .35;
    int width, height;
    Color color;
    long Id = 1L;
    public Player(double x, double y, int width, int height, Color color) {
        this.x = x; this.y = y;
        this.width = width; this.height = height;
        this.color = color;
    }

    public void move(ArrayList keys) {
        if (keys.contains('w')) {this.velY = -10;}
        if (keys.contains('s')) {this.velY = 10;}
        if (keys.contains('a')) {this.velX = -10;}
        if (keys.contains('d')) {this.velX = 10;}
        if (!(keys.contains('a') || keys.contains('d'))) {this.velX *= this.friction;}
        if (!(keys.contains('w') || keys.contains('s'))) {this.velY *= this.friction;}
        this.x += this.velX;
        this.y += this.velY;
    }

    public byte[] getBytes() throws Exception {
        ByteArrayOutputStream byteOut = new ByteArrayOutputStream();
        ObjectOutputStream out = new ObjectOutputStream(byteOut);
        out.writeObject(this);
        out.flush();
        return byteOut.toByteArray();
    }

    public static Player toPlayer(byte[] bytes) throws Exception {
        ByteArrayInputStream byteOut = new ByteArrayInputStream(bytes);
        ObjectInputStream out = new ObjectInputStream(byteOut);
        return (Player) out.readObject();
    }
}
