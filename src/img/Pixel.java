package img;

public class Pixel {
    private final byte RED, GREEN, BLUE;

    public Pixel() {
        this((byte) 0, (byte) 0, (byte) 0);
    }
    public Pixel(byte RED, byte GREEN, byte BLUE) {
        this.RED = RED;
        this.GREEN = GREEN;
        this.BLUE = BLUE;
    }

    public int toRGB() {
        int r = RED  & 0xFF;
        int g = GREEN & 0xFF;
        int b = BLUE & 0xFF;
        return (r << 16) | (g << 8) | b;
    }
}