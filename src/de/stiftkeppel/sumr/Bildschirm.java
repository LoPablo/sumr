package de.stiftkeppel.sumr;

import java.awt.*;
import java.awt.event.WindowEvent;
import javax.swing.*;

/**
 * Die Klasse {@code de.stiftkeppel.sumr.Bildschirm} repräsentiert das Anwendungsfenster mit einer
 * Zeichenfläche.
 *
 *
 * <h2>Spickzettel der wichtigsten Befehle</h2>
 * <ul>
 *   <li>{@link #setzePosition(int, int)} – verschiebt das Fenster auf dem de.stiftkeppel.sumr.Bildschirm.</li>
 *   <li>{@link #holeXPosition()} und {@link #holeYPosition()} – liefert die aktuelle Fensterposition.</li>
 *   <li>{@link #holeBreite()} und {@link #holeHoehe()} – liefert Breite und Höhe des Panels.</li>
 *   <li>{@link #loescheAlles(Color)} – löscht den Inhalt mit einer Farbe.</li>
 *   <li>{@link #loescheAlles()} – löscht den Inhalt und setzt ihn auf Weiß.</li>
 *   <li>{@link #zeichneAlles()} – zeichnet den aktuellen Frame und wartet bis zum nächsten Frame.</li>
 *   <li>{@link #warte(int)} – pausiert die Ausführung für eine bestimmte Zeit.</li>
 * </ul>
 *
 * <h2>Beispiel</h2>
 * <pre>{@code
 * de.stiftkeppel.sumr.Bildschirm screen = new de.stiftkeppel.sumr.Bildschirm(100, 100, 400, 300, "Mein Fenster");
 * screen.allesLoeschen();         // de.stiftkeppel.sumr.Bildschirm weiß füllen
 * // hier könnte man eigene Zeichenoperationen ausführen
 * screen.allesZeichnen();         // alles anzeigen und Frame-Limit einhalten
 * }</pre>
 */
public class Bildschirm {

    static Bildschirm mainWindow;

    JFrame frame;
    libPanel panel;
    private libFrameTimer timer;

    double lastFrameTime = 0;

    /**
     * Erstellt einen neuen de.stiftkeppel.sumr.Bildschirm mit vorgegebener Position, Größe und Fenstertitel.
     *
     * @param xPosition X-Position des Fensters auf dem de.stiftkeppel.sumr.Bildschirm
     * @param yPosition Y-Position des Fensters auf dem de.stiftkeppel.sumr.Bildschirm
     * @param breite    Breite des Zeichenbereichs (in Pixel)
     * @param hoehe     Höhe des Zeichenbereichs (in Pixel)
     * @param fenstertitel Titel, der im Fensterrahmen angezeigt wird
     */
    public Bildschirm(int xPosition, int yPosition, int breite, int hoehe, String fenstertitel) {
        // initialize JFrame



        frame = new JFrame();
        frame.setTitle(fenstertitel);
        frame.setResizable(false);
        frame.setLocation(xPosition, yPosition);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setFocusable(true);

        // add GamePanel to the JFrame
        panel = new libPanel(breite, hoehe);
        frame.add(panel);
        frame.pack();
        frame.setVisible(true);

        timer = new libFrameTimer(16660000);
        timer.startFrame();

        mainWindow = this;
    }

    /**
     * Erstellt einen de.stiftkeppel.sumr.Bildschirm an der Standardposition (100,100) mit gegebener Panelgröße.
     *
     * @param breite  Breite des Zeichenbereichs
     * @param hoehe Höhe des Zeichenbereichs
     * @param fenstertitel       Titel des Fensters
     */
    public Bildschirm(int breite, int hoehe, String fenstertitel) {
        this(100, 100, breite, hoehe, fenstertitel);
    }

    /**
     * @hidden
     */
    private void drawFpsString(String s) {
        Graphics2D graphics = panel.getGraphicsLayer();
        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graphics.setColor(Color.GREEN);
        graphics.fillRect(0, 0, 50, 10);
        graphics.setColor(Color.BLACK);
        graphics.drawString(s, 0, 10);
    }

    /**
     * @hidden
     */
    private int getMaxRefreshRate() {
        int maxRate = 30;

        GraphicsEnvironment env = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice[] devices = env.getScreenDevices();
        for (int l = 0; l < devices.length; l++) {
            DisplayMode mode = devices[l].getDisplayMode();
            int rate = mode.getRefreshRate();
            if (rate > maxRate) maxRate = rate;
        }

        return maxRate;
    }

    /**
     * Setzt die Position des Fensters auf dem de.stiftkeppel.sumr.Bildschirm.
     *
     * @param xPosition neue X-Position des Fensters
     * @param yPosition neue Y-Position des Fensters
     */
    public void setzePosition(int xPosition, int yPosition) {
        frame.setLocation(xPosition, yPosition);
    }

    /**
     * Gibt die aktuelle X-Position des Fensters zurück.
     *
     * @return X-Position des Fensters
     */
    public int holeXPosition() {
        return frame.getLocation().x;
    }

    /**
     * Gibt die aktuelle Y-Position des Fensters zurück.
     *
     * @return Y-Position des Fensters
     */
    public int holeYPosition() {
        return frame.getLocation().y;
    }

    /**
     * Gibt die Breite des Zeichenbereichs zurück.
     *
     * @return Breite des Panels in Pixeln
     */
    public int holeBreite() {
        return panel.getWidth();
    }

    /**
     * Gibt die Höhe des Zeichenbereichs zurück.
     *
     * @return Höhe des Panels in Pixeln
     */
    public int holeHoehe() {
        return panel.getHeight();
    }

    /**
     * Löscht den Inhalt des Panels und füllt es mit der angegebenen Farbe.
     *
     * @param c Farbe, mit der das Panel gefüllt wird
     */
    public void loescheAlles(Color c) {
        Graphics2D graphics = panel.getGraphicsLayer();
        graphics.setColor(c);
        graphics.fillRect(0, 0, panel.getWidth(), panel.getHeight());
    }

    /**
     * Löscht den Inhalt des Panels und füllt es mit Weiß.
     */
    public void loescheAlles() {
        loescheAlles(Color.WHITE);
    }

    /**
     * Aktualisiert die Anzeige. Zeichnet alles seit dem letzten Löschen.
     */
    public void zeichneAlles() {
        drawFpsString(Math.floor(1000000000 / lastFrameTime) + "fps");
        panel.repaint();
        lastFrameTime = timer.waitFrame();
    }

    /**
     * Pausiert die Ausführung für die angegebene Dauer.
     *
     * @param zeit Zeit in Millisekunden, die gewartet werden soll
     */
    public void warte(int zeit) {
        try {
            Thread.sleep(zeit);
        } catch (Exception e) {
            // ignoriert Ausnahme
        }
    }

    public void schließen(){
        frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_CLOSING));
    }

    public void zeichnungAnzeigen(){
        this.zeichneAlles();
    }

}