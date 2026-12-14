package util;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;

/**
 * Code diye hammer cursor banay (kono image file lagbe na).
 */
public final class CursorFactory {
    private CursorFactory() { }

    public static Cursor createHammerCursor() {
        int size = 48;
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.rotate(-Math.PI / 4, size / 2.0, size / 2.0);

        // handle
        g.setColor(new Color(150, 100, 50));
        g.fillRoundRect(21, 14, 7, 32, 4, 4);
        // head
        g.setColor(new Color(235, 150, 40));
        g.fillRoundRect(8, 6, 33, 16, 8, 8);
        g.setColor(new Color(150, 80, 10));
        g.setStroke(new BasicStroke(2f));
        g.drawRoundRect(8, 6, 33, 16, 8, 8);
        g.dispose();

        return Toolkit.getDefaultToolkit().createCustomCursor(img, new Point(10, 10), "hammer");
    }
}
