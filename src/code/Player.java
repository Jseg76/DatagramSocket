package code;

import java.io.*;

public class Player implements Serializable {
    double x, y;
    int width, height;
    long Id = 1L;
    public Player(double x, double y, int width, int height) {
        this.x = x; this.y = y;
        this.width = width; this.height = height;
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
