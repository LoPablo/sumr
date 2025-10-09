package de.stiftkeppel.sumr;

import java.awt.event.*;

/**
 * Die Klasse {@code de.stiftkeppel.sumr.Tastatur} verfolgt Tastendrücke und merkt sich,
 * ob eine Taste aktuell gedrückt gehalten wird oder ob sie seit dem letzten
 * Abfragen gedrückt wurde.
 *
 * <h2>Spickzettel</h2>
 * <ul>
 *   <li>{@link #wurdeTasteGedrueckt(char)} – einmaliges Drücken per Buchstabe/Ziffer (case-insensitive).</li>
 *   <li>{@link #wurdeTasteGedrueckt(Tasten)} – einmaliges Drücken per Sondertaste.</li>
 *   <li>{@link #istTasteGedrueckt(char)} – hält die Taste gerade? (per KeyCode).</li>
 * </ul>
 *
 * <h2>Beispiel</h2>
 * <pre>{@code
 * de.stiftkeppel.sumr.Tastatur t = new de.stiftkeppel.sumr.Tastatur();
 * if (t.tasteWurdeGedrueckt('a')) {
 *     System.out.println("A wurde gedrückt");
 * }
 * if (t.tasteWurdeGedrueckt(de.stiftkeppel.sumr.Tastatur.BesondereTasten.LEERTASTE)) {
 *     System.out.println("Leertaste einmalig gedrückt");
 * }
 * if (t.tasteIstGedrueckt('b') {
 *     System.out.println("B wurde gedrückt");
 * }
 * }</pre>
 */
public class Tastatur {
    private boolean[] keyPressedTable;
    private boolean[] keyDownTable;

    /**
     * Häufig genutzte Sondertasten als komfortable Auswahl.
     */
    public static enum Tasten {
        ALT(KeyEvent.VK_ALT),
        SHIFT(KeyEvent.VK_SHIFT),
        STRG(KeyEvent.VK_CONTROL),
        LEERTASTE(KeyEvent.VK_SPACE),
        ENTER(KeyEvent.VK_ENTER),
        HOCH(KeyEvent.VK_UP),
        RUNTER(KeyEvent.VK_DOWN),
        LINKS(KeyEvent.VK_LEFT),
        RECHTS(KeyEvent.VK_RIGHT),
        ESCAPE(KeyEvent.VK_ESCAPE),
        PLUS(KeyEvent.VK_PLUS),
        MINUS(KeyEvent.VK_MINUS);

        final int keyCode;

        Tasten(int keyCode) {
            this.keyCode = keyCode;
        }
    }

    /**
     * Initialisiert die de.stiftkeppel.sumr.Tastatur.
     * Gibt eine Meldung aus, falls kein de.stiftkeppel.sumr.Bildschirm vorhanden ist.
     */
    public Tastatur() {
        keyPressedTable = new boolean[128];
        keyDownTable    = new boolean[128];
        for (int i = 0; i < 128; i++) {
            keyPressedTable[i] = false;
            keyDownTable[i]    = false;
        }

        if (Bildschirm.mainWindow == null) {
            System.out.println("Kein de.stiftkeppel.sumr.Bildschirm gefunden.");
        } else {
            Bildschirm.mainWindow.frame.addKeyListener(new KeyAdapter() {
                public void keyPressed(KeyEvent e) {
                    int keyCode = e.getKeyCode();
                    if (keyCode >= 0 && keyCode < 128) {
                        keyPressedTable[keyCode] = true;
                        keyDownTable[keyCode] = true;
                    }
                }

                public void keyReleased(KeyEvent e) {
                    int keyCode = e.getKeyCode();
                    if (keyCode >= 0 && keyCode < 128) {
                        keyDownTable[keyCode] = false;
                    }
                }

            });
        }
    }


    /**
     * @hidden
     */
    private int mapCharToKeyCode(char c) {
        if (Character.isLetter(c)) {
            return Character.toUpperCase(c); // 'a' -> 65, 'A' -> 65
        }
        if (Character.isDigit(c)) {
            return c; // '0'..'9' haben KeyCodes 48..57
        }
        return -1; // unbekannt
    }

    /**
     * Prüft, ob die per {@code char} angegebene Taste seit dem letzten Aufruf
     * gedrückt wurde.
     *
     * @param c Buchstabe oder Ziffer (Groß-/Kleinschreibung egal)
     * @return {@code true}, wenn die Taste gedrückt wurde, sonst {@code false}
     */
    public boolean wurdeTasteGedrueckt(char c) {
        int keyCode = mapCharToKeyCode(c);
        return wurdeTasteGedrueckt(keyCode);
    }

    /**
     * Prüft, ob die per {@code char} angegebene Taste aktuell gehalten wird.
     *
     * @param c Buchstabe oder Ziffer (Groß-/Kleinschreibung egal)
     * @return {@code true}, wenn die gehalten, sonst {@code false}
     */
    public boolean istTasteGedrueckt(char c) {
        int keyCode = mapCharToKeyCode(c);
        return istTasteGedrueckt(keyCode);
    }

    /**
     * Prüft, ob die angegebene Sondertaste seit dem letzten Aufruf
     * gedrückt wurde.
     *
     * @param b Sondertaste aus {@link Tasten}
     * @return {@code true}, wenn  gedrückt, sonst {@code false}
     */
    public boolean wurdeTasteGedrueckt(Tasten b) {
        return wurdeTasteGedrueckt(b.keyCode);
    }

    /**
     * @hidden
     */
    private boolean wurdeTasteGedrueckt(int keyCode) {
        if (keyCode >= 0 && keyCode < 128 &&  keyPressedTable[keyCode]== true) {
            keyPressedTable[keyCode] = false;
            return true;
        }
        return false;
    }

    /**
     * @hidden
     */
    private boolean istTasteGedrueckt(int keyCode) {
        if (keyCode >= 0 && keyCode < 128 && keyDownTable[keyCode] == true) {
            return true;
        }
        return false;
    }
}