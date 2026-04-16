package util;

import img.Image;
import java.awt.image.BufferedImage;

public class ImageUtils {
    public static BufferedImage toBufferedImage(Image image) {
        int width  = image.getWidth();
        int height = image.getHeight();
        BufferedImage bi = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = image.getPixel(x, y).toRGB();
                bi.setRGB(x, y, rgb);
            }
        }
        return bi;
    }
}