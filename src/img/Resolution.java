package img;

public enum Resolution {
    SD(640, 360),
    HD(1280, 720),
    FHD(1920, 1080),
    UHD(3840, 2160);

    public final int width;
    public final int height;

    Resolution(int width, int height) {
        this.width = width;
        this.height = height;
    }
}