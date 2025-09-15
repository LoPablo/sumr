package de.stiftkeppel.sumr;

import java.awt.*;
import java.awt.image.*;
import javax.swing.*;


class libPanel extends JPanel
{
    private BufferedImage buffer;
    private Graphics2D graphicsLayer;

    public libPanel(int width, int height) {
        buffer = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        graphicsLayer = buffer.createGraphics();
        graphicsLayer.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        setPreferredSize(new Dimension(width, height));
        setLayout(null);
        setDoubleBuffered(false);
    }

    public void setSize(int width, int height) {
        setPreferredSize(new Dimension(width, height));
        buffer = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        graphicsLayer = buffer.createGraphics();
    }

    public Graphics2D getGraphicsLayer() {
        return graphicsLayer;
    }

    public void paintComponent(Graphics graphics) {
        graphics.drawImage(buffer, 0, 0, null);
    }
}
