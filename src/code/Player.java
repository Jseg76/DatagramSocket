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
    String user = "Levi";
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
//Academy Engraved LET
//Al Bayan
//Al Nile
//Al Tarikh
//American Typewriter
//Andale Mono
//Apple Braille
//Apple Chancery
//Apple Color Emoji
//Apple SD Gothic Neo
//Apple Symbols
//AppleGothic
//AppleMyungjo
//Arial
//Arial Black
//Arial Hebrew
//Arial Hebrew Scholar
//Arial Narrow
//Arial Rounded MT Bold
//Arial Unicode MS
//Avenir
//Avenir Next
//Avenir Next Condensed
//Ayuthaya
//Baghdad
//Bangla MN
//Bangla Sangam MN
//Baskerville
//Beirut
//Big Caslon
//Bodoni 72
//Bodoni 72 Oldstyle
//Bodoni 72 Smallcaps
//Bodoni Ornaments
//Bradley Hand
//Brush Script MT
//Chalkboard
//Chalkboard SE
//Chalkduster
//Charter
//Cochin
//Comic Sans MS
//Copperplate
//Corsiva Hebrew
//Courier New
//Damascus
//DecoType Naskh
//Devanagari MT
//Devanagari Sangam MN
//Dialog
//DialogInput
//Didot
//DIN Alternate
//DIN Condensed
//Diwan Kufi
//Diwan Thuluth
//Euphemia UCAS
//Farah
//Farisi
//Futura
//Galvji
//GB18030 Bitmap
//Geeza Pro
//Geneva
//Georgia
//Gill Sans
//Grantha Sangam MN
//Gujarati MT
//Gujarati Sangam MN
//Gurmukhi MN
//Gurmukhi MT
//Gurmukhi Sangam MN
//Heiti SC
//Heiti TC
//Helvetica
//Helvetica Neue
//Herculanum
//Hiragino Maru Gothic ProN
//Hiragino Mincho ProN
//Hiragino Sans
//Hiragino Sans GB
//Hoefler Text
//Impact
//InaiMathi
//ITF Devanagari
//ITF Devanagari Marathi
//Kailasa
//Kannada MN
//Kannada Sangam MN
//Kefa III
//Khmer MN
//Khmer Sangam MN
//Kohinoor Bangla
//Kohinoor Devanagari
//Kohinoor Gujarati
//Kohinoor Telugu
//Kokonor
//Krungthep
//KufiStandardGK
//Lao MN
//Lao Sangam MN
//Lucida Grande
//Luminari
//Malayalam MN
//Malayalam Sangam MN
//Marker Felt
//Menlo
//Microsoft Sans Serif
//Mishafi
//Mishafi Gold
//Monaco
//Monospaced
//Mshtakan
//Mukta Mahee
//Muna
//Myanmar MN
//Myanmar Sangam MN
//Nadeem
//New Peninim MT
//Noteworthy
//Noto Nastaliq Urdu
//Noto Sans Batak
//Noto Sans Kannada
//Noto Sans Myanmar
//Noto Sans NKo
//Noto Sans Oriya
//Noto Sans Syriac
//Noto Sans Tagalog
//Noto Serif Myanmar
//Optima
//Oriya MN
//Oriya Sangam MN
//Palatino
//Papyrus
//Party LET
//Phosphate
//PingFang HK
//PingFang MO
//PingFang SC
//PingFang TC
//Plantagenet Cherokee
//PT Mono
//PT Sans
//PT Sans Caption
//PT Sans Narrow
//PT Serif
//PT Serif Caption
//Raanana
//Rockwell
//Sana
//SansSerif
//Sathu
//Savoye LET
//Serif
//Shree Devanagari 714
//SignPainter
//Silom
//Sinhala MN
//Sinhala Sangam MN
//Skia
//Snell Roundhand
//Songti SC
//Songti TC
//STIX Two Math
//STIX Two Text
//STSong
//Sukhumvit Set
//Symbol
//Tahoma
//Tamil MN
//Tamil Sangam MN
//Telugu MN
//Telugu Sangam MN
//Thonburi
//Times New Roman
//Trattatello
//Trebuchet MS
//Verdana
//Waseem
//Webdings
//Wingdings
//Wingdings 2
//Wingdings 3
//Zapf Dingbats
//Zapfino
