package display;

import img.Image;
import img.Resolution;
import util.ImageUtils;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class Display {
    public static void main(String[] args) {
        Image image = new Image(Resolution.HD);
        image.colored();
        BufferedImage bi = ImageUtils.toBufferedImage(image);

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Image Display");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JLabel label = new JLabel(new ImageIcon(bi));
            frame.getContentPane().add(label, BorderLayout.CENTER);

            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}