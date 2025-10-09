package de.stiftkeppel.sumr;

import java.awt.*;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;

/**
 * Die Klasse {@code de.stiftkeppel.sumr.Stift} ist ein „Zeichenstift“, mit dem man
 * Linien, Texte und einfache Formen auf dem de.stiftkeppel.sumr.Bildschirm malen kann.
 *
 * <p>
 * Ein de.stiftkeppel.sumr.Stift hat eine Position (x,y), eine Richtung (Winkel) und
 * kann entweder „oben“ (zeichnet nicht) oder „unten“ (zeichnet) sein.
 * </p>
 *
 * <h2>Spickzettel der wichtigsten Befehle</h2>
 * <ul>
 *   <li>{@link #runter()} – de.stiftkeppel.sumr.Stift absenken (zeichnet)</li>
 *   <li>{@link #hoch()} – de.stiftkeppel.sumr.Stift anheben (zeichnet nicht)</li>
 *   <li>{@link #bewegeUm(int)} – bewegt den de.stiftkeppel.sumr.Stift um eine Anzahl Schritte in aktueller Richtung</li>
 *   <li>{@link #dreheUm(int)} – dreht den de.stiftkeppel.sumr.Stift um Grad im Uhrzeigersinn</li>
 *   <li>{@link #dreheBis(int)} – setzt den de.stiftkeppel.sumr.Stift auf einen absoluten Winkel</li>
 *   <li>{@link #schreibeText(String)} – schreibt Text an aktueller Position</li>
 *   <li>{@link #zeichneKreis(int)} – zeichnet einen Kreis mit gegebenem Radius</li>
 *   <li>{@link #zeichneRechteck(int, int)} – zeichnet ein Rechteck (Breite, Höhe)</li>
 * </ul>
 *
 * <h2>Beispiel</h2>
 * <pre>{@code
 * de.stiftkeppel.sumr.Stift stift = new de.stiftkeppel.sumr.Stift();
 * stift.setzeRunter();          // de.stiftkeppel.sumr.Stift runter: zeichnet jetzt
 * stift.bewegeUm(100);          // Linie 100 Pixel nach rechts
 * stift.dreheUm(90);            // Richtung nach unten
 * stift.bewegeUm(50);           // Linie 50 Pixel nach unten
 * stift.zeichneKreis(30);       // Kreis mit Radius 30 zeichnen
 * stift.schreibeText("Hallo!");
 * }</pre>
 */
public class Stift {

    /** Aktuelle X-Position des Stifts. */
    protected int xPosition;

    /** Aktuelle Y-Position des Stifts. */
    protected int yPosition;

    /** Aktueller Winkel in Grad (0 = rechts, 90 = unten, 180 = links, 270 = oben). */
    protected int angle;

    /** {@code true}, wenn der de.stiftkeppel.sumr.Stift unten ist (zeichnet Linien). */
    protected boolean down;

    /** Das Panel, auf dem gezeichnet wird. */
    protected libPanel panel;

    protected Bildschirm lastBildchirm;

    /**
     * Erzeugt einen neuen de.stiftkeppel.sumr.Stift.
     * Anfangsposition: (0,0), Winkel = 0°, de.stiftkeppel.sumr.Stift oben (zeichnet noch nicht).
     */
    public Stift(){
        if (Bildschirm.mainWindow == null) {
            System.out.println("Kein de.stiftkeppel.sumr.Bildschirm gefunden.");
            return;
        } else {
            this.lastBildchirm = Bildschirm.mainWindow;
            panel = this.lastBildchirm.panel;
        }
        xPosition = 0;
        yPosition = 0;
        angle = 0;
        down = false;
    }

    /**
     * Bewegt den de.stiftkeppel.sumr.Stift an eine bestimmte Stelle.
     * Wenn der de.stiftkeppel.sumr.Stift unten ist, wird eine Linie dorthin gezeichnet.
     *
     * @param xPosition neue X-Position
     * @param yPosition neue Y-Position
     */
    public void bewegeBis(int xPosition, int yPosition){
        int tmpX = this.xPosition;
        int tmpY = this.yPosition;
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        if (down) {
            getGraphics().drawLine(tmpX, tmpY, xPosition, yPosition);
        }
    }

    /**
     * Bewegt den de.stiftkeppel.sumr.Stift um eine bestimmte Schrittzahl
     * in die aktuelle Richtung.
     * Wenn der de.stiftkeppel.sumr.Stift unten ist, wird eine Linie gezeichnet.
     *
     * @param schritteInRichtung Anzahl der Schritte
     */
    public void bewegeUm(int schritteInRichtung){
        int g = (int) (Math.sin(Math.toRadians(this.angle)) * schritteInRichtung);
        int a = (int) (Math.cos(Math.toRadians(this.angle)) * schritteInRichtung);
        int tmpX = this.xPosition;
        int tmpY = this.yPosition;
        this.xPosition += a;
        this.yPosition += g;

        if (down) {
            getGraphics().drawLine(tmpX, tmpY, xPosition, yPosition);
        }
    }

    /**
     * Setzt den Winkel des Stifts direkt.
     *
     * @param angle neuer Winkel in Grad (0 = rechts, 90 = unten, …)
     */
    public void dreheBis(int angle) {
        this.angle = angle;
    }

    /**
     * Dreht den de.stiftkeppel.sumr.Stift relativ um {@code angle}.
     * Positive Werte = Drehung im Uhrzeigersinn.
     * Negative Werte = Drehung gegen den Uhrzeigersinn.
     *
     * @param angle Drehwinkel in Grad
     */
    public void dreheUm(int angle){
        this.angle = (this.angle + angle) % 360;
        if (this.angle < 0) {
            this.angle += 360;
        }
    }

    /** Hebt den de.stiftkeppel.sumr.Stift an – es wird nichts mehr gezeichnet. */
    public void hoch(){
        down = false;
    }

    /** Senkt den de.stiftkeppel.sumr.Stift ab – Bewegungen zeichnen Linien. */
    public void runter(){
        down = true;
    }

    /**
     * Liefert den aktuellen Winkel.
     *
     * @return Winkel in Grad (0–359)
     */
    public int holeAktuellenWinkel(){
        return angle;
    }

    /**
     * Prüft, ob der de.stiftkeppel.sumr.Stift unten ist.
     *
     * @return {@code true}, wenn der de.stiftkeppel.sumr.Stift unten ist, sonst {@code false}
     */
    public boolean istUnten(){
        return down;
    }

    /**
     * Schreibt Text an die aktuelle Position des Stifts.
     *
     * @param text Text, der ausgegeben wird
     */
    public void schreibeText(String text){
        getGraphics().drawString(text, this.xPosition,this.yPosition);
    }

    /**
     * Zeichnet einen Kreis um die aktuelle Stiftposition.
     *
     * @param radius Radius des Kreises
     */
    public void zeichneKreis(int radius){
        Shape theCircle = new Ellipse2D.Double(xPosition - radius, yPosition - radius, 2.0 * radius, 2.0 * radius);
        getGraphics().draw(theCircle);
    }

    public void zeichneOval(int radiusHoehe, int radiusBreite) {
        Shape theOval = new Ellipse2D.Double(xPosition-radiusBreite, yPosition - radiusHoehe, 2.0 * radiusBreite, 2.0 * radiusHoehe);
        getGraphics().draw(theOval);
    }

    public void zeichneTeilKreis(int radius, int startWinkel, int endWinkel){
        Shape semiCircle = new Arc2D.Double(xPosition-radius, yPosition-radius, 2.0 * radius, 2.0 *radius, 1.0*startWinkel, 1.0*endWinkel, Arc2D.OPEN);
        getGraphics().draw(semiCircle);
    }

    protected Graphics2D getGraphics() {
        Graphics2D graphics = panel.getGraphicsLayer();
        graphics.setColor(Color.BLACK);
        return graphics;
    }

    /**
     * Zeichnet ein Rechteck mit linker oberer Ecke an der aktuellen Position.
     *
     * @param breite Breite des Rechtecks
     * @param hoehe  Höhe des Rechtecks
     */
    public void zeichneRechteck(int breite, int hoehe){

        getGraphics().drawRect(xPosition, yPosition, breite, hoehe);
    }

    public void zeichneAusgefuelltesRechteck(int breite, int hoehe){
        getGraphics().fillRect(xPosition, yPosition, breite, hoehe);
    }
}