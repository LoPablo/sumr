package de.stiftkeppel.sumr;

import java.awt.*;

public class Buntstift extends Stift {
    private Color color;
    private int strokeWidth;

    public Buntstift() {
        this.color = Color.BLACK;
        this.strokeWidth = 1;
    }

    public void setzeFarbe(Color color) {
        this.color = color;
    }

    public void setzeBreite(int breite) {
        this.strokeWidth = breite;
    }

    public void setzeFarbe(int rot, int gruen, int blau) {
        this.color = new Color(rot, gruen, blau);
    }

    /**
     * @hidden
     */
    @Override
    protected  Graphics2D getGraphics() {
        Graphics2D graphics = this.panel.getGraphicsLayer();
        graphics.setColor(this.color);
        graphics.setStroke(new BasicStroke(strokeWidth));
        return graphics;
    }

}
