package img;

public class Image {
    private final Pixel[][] image;

    public Image() {
        this(Resolution.SD);
    }
    public Image(Resolution resolution) {
        image = new Pixel[resolution.height][resolution.width];
    }

    public int getHeight() {
        return image.length;
    }
    public int getWidth() {
        return image[0].length;
    }
    public Pixel getPixel(int x, int y) {
        return image[y][x];
    }

    // An experimental method that transforms the image object into a black image.
    public void black() {
        for (int i = 0; i < image.length; i++)
            for (int j = 0; j < image[i].length; j++)
                image[i][j] = new Pixel();
    }
    // An experimental method that transforms the image object into an image with a semi-random color pattern.
    public void colored() {
        for (int i = 0; i < image.length; i++)
            for (int j = 0; j < image[i].length; j++)
                image[i][j] = new Pixel((byte) Math.min(i*((int)(Math.random()*5)), 255), (byte) Math.min(j*((int)(Math.random()*5)), 255), (byte) (Math.random()*256));
    }
}