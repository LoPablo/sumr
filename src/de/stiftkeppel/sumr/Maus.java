package de.stiftkeppel.sumr;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

/**
 * Die Klasse {@code de.stiftkeppel.sumr.Maus} liefert Informationen über Mausposition,
 * Mausradbewegung und die Zustände der Maustasten.
 *
 * <p>Die Klasse merkt sich die aktuelle X‑ und Y‑Position der de.stiftkeppel.sumr.Maus sowie,
 * ob die linke, rechte oder mittlere Maustaste gedrückt wurde. Außerdem
 * wird gezählt, wie viele „Schritte“ das Mausrad seit dem letzten Abfragen gedreht wurde.</p>
 *
 * <h2>Spickzettel der wichtigsten Befehle</h2>
 * <ul>
 *   <li>{@link #holeXPosition()} und {@link #holeYPosition()} – liefert die aktuelle Mausposition.</li>
 *   <li>{@link #istLinkeTasteGedrueckt()} – einmalig wahr, wenn die linke Taste gedrückt wurde.</li>
 *   <li>{@link #istRechteTasteGedrueckt()} – einmalig wahr, wenn die rechte Taste gedrückt wurde.</li>
 *   <li>{@link #istMittlereTasteGedrueckt()} – einmalig wahr, wenn die mittlere Taste gedrückt wurde.</li>
 *   <li>{@link #holeMausradSchritte()} – Anzahl der Mausrad‑„Schritte“ seit dem letzten Aufruf.</li>
 * </ul>
 *
 * <h2>Beispiel</h2>
 * <pre>{@code
 * de.stiftkeppel.sumr.Maus maus = new de.stiftkeppel.sumr.Maus();
 * int x = maus.holeXPosition();
 * int y = maus.holeYPosition();
 * if (maus.istLinkeTasteGedrueckt()) {
 *     System.out.println("Linksklick registriert!");
 * }
 * int wheel = maus.holeMausradSchritte();
 * if (wheel != 0) {
 *     System.out.println("Mausrad wurde bewegt: " + wheel);
 * }
 * }</pre>
 */
public class Maus {
    private int x, y;
    private boolean buttonL, buttonR, buttonM;
    private int wheelNotches;

    /**
     * Erstellt ein neues de.stiftkeppel.sumr.Maus-Objekt und registriert die notwendigen MouseListener.
     */
    public Maus(){
        buttonL = false;
        buttonR = false;
        buttonM = false;
        wheelNotches = 0;

        if (Bildschirm.mainWindow == null) {
            System.out.println("Kein de.stiftkeppel.sumr.Bildschirm gefunden.");
        } else {
            Bildschirm.mainWindow.panel.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    switch (e.getButton()) {
                        case MouseEvent.BUTTON1 -> buttonL = true;
                        case MouseEvent.BUTTON2 -> buttonM = true;
                        case MouseEvent.BUTTON3 -> buttonR = true;
                    }
                }
            });

            Bildschirm.mainWindow.panel.addMouseMotionListener(new MouseAdapter() {
                @Override
                public void mouseMoved(MouseEvent e) {
                    x = e.getX();
                    y = e.getY();
                }

                @Override
                public void mouseDragged(MouseEvent e) {
                    x = e.getX();
                    y = e.getY();
                }
            });

            Bildschirm.mainWindow.panel.addMouseWheelListener(new MouseAdapter() {
                @Override
                public void mouseWheelMoved(MouseWheelEvent e) {
                    wheelNotches += e.getWheelRotation();
                }
            });
        }
    }

    /**
     * Liefert die aktuelle X‑Position der de.stiftkeppel.sumr.Maus.
     *
     * @return X‑Position in Pixeln
     */
    public int holeXPosition() {
        return x;
    }

    /**
     * Liefert die aktuelle Y‑Position der de.stiftkeppel.sumr.Maus.
     *
     * @return Y‑Position in Pixeln
     */
    public int holeYPosition() {
        return y;
    }

    /**
     * Prüft, ob die linke Maustaste gedrückt wurde.
     *
     * @return {@code true}, wenn linke Taste gedrückt wurde, sonst {@code false}
     */
    public boolean istLinkeTasteGedrueckt(){
        if (buttonL) {
            buttonL = false;
            return true;
        }
        return false;
    }

    /**
     * Prüft, ob die rechte Maustaste gedrückt wurde.
     *
     * @return {@code true}, wenn rechte Taste gedrückt wurde, sonst {@code false}
     */
    public boolean istRechteTasteGedrueckt(){
        if (buttonR) {
            buttonR = false;
            return true;
        }
        return false;
    }

    /**
     * Prüft, ob die mittlere Maustaste (Scrollrad) gedrückt wurde.
     * Gibt nur einmal {@code true} zurück und setzt das Flag zurück.
     *
     * @return {@code true}, wenn mittlere Taste gedrückt wurde, sonst {@code false}
     */
    public boolean istMittlereTasteGedrueckt(){
        if (buttonM) {
            buttonM = false;
            return true;
        }
        return false;
    }

    /**
     * Liefert die Anzahl der Mausrad‑„Schritte“ seit dem letzten Aufruf und setzt den Zähler zurück.
     *
     * @return Summe der Mausradbewegungen (positiv = nach unten, negativ = nach oben)
     */
    public int holeMausradSchritte(){
        int tmp = wheelNotches;
        wheelNotches = 0;
        return tmp;
    }
}