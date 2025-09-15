package de.stiftkeppel.sumr;

import javax.swing.*;
import java.awt.event.ActionEvent;

/**
 * Die Klasse {@code de.stiftkeppel.sumr.Textfeld}  erstellt eine Texteingabe auf dem {@code de.stiftkeppel.sumr.Bildschirm}
 *
 * <h2>Spickzettel</h2>
 * <ul>
 *   <li>{@link #holeText()} – aktuellen Text lesen</li>
 *   <li>{@link #setzeText(String)} – Text setzen</li>
 *   <li>{@link #wurdeBestaetigt()} – liefert einmalig {@code true}, wenn zuletzt mit Enter bestätigt</li>
 * </ul>
 *
 * <h2>Beispiel</h2>
 * <pre>{@code
 * de.stiftkeppel.sumr.Textfeld tf = new de.stiftkeppel.sumr.Textfeld(200, 24, 20, 20);
 * tf.setzeText("Name eingeben und Enter drücken");
 * // in der Spiel-/GUI-Schleife
 * if (tf.wurdeBestaetigt()) {
 *     System.out.println("Eingabe: " + tf.holeText());
 * }
 * }</pre>
 */
public class Textfeld {

    private boolean wasSubmitted;
    private JTextField textfield;

    /**
     * Erzeugt ein de.stiftkeppel.sumr.Textfeld und fügt es dem Panel des Hauptfensters hinzu.
     *
     * @param breite    Breite des Textfelds in Pixeln
     * @param hoehe     Höhe des Textfelds in Pixeln
     * @param xPosition X-Position relativ zur linken oberen Ecke des Fensters
     * @param yPosition Y-Position relativ zur linken oberen Ecke des Fensters
     */
    public Textfeld(int breite, int hoehe, int xPosition, int yPosition) {
        if (Bildschirm.mainWindow == null) {
            System.out.println("Kein de.stiftkeppel.sumr.Bildschirm gefunden.");
            return;
        } else {
            textfield = new JTextField();
            textfield.addActionListener(new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    wasSubmitted = true;
                }
            });
            Bildschirm.mainWindow.panel.add(textfield);
            textfield.setLocation(xPosition,yPosition);
            textfield.setSize(breite,hoehe);
        }
    }

    /**
     * Erzeugt ein de.stiftkeppel.sumr.Textfeld an der Position (0,0) mit der angegebenen Größe.
     *
     * @param breite Breite des Textfelds
     * @param hoehe  Höhe des Textfelds
     */
    public Textfeld(int breite, int hoehe){
        this(breite, hoehe, 0, 0);
    }

    /**
     * Liefert den aktuellen Inhalt des Textfelds.
     * @return Text im Feld (nie {@code null})
     */
    public String holeText(){
        return textfield.getText();
    }

    /**
     * Setzt den angezeigten Text im de.stiftkeppel.sumr.Textfeld.
     * @param text neuer Text ({@code null} wird als leere Zeichenkette behandelt)
     */
    public void setzeText(String text){
        textfield.setText(text);
    }

    /**
     * Liefert einmalig {@code true}, wenn das de.stiftkeppel.sumr.Textfeld seit dem letzten Aufruf
     * per Enter bestätigt wurde.
     *
     * @return {@code true}, wenn zuletzt bestätigt, sonst {@code false}
     */
    public boolean wurdeBestaetigt(){
        boolean tmp = wasSubmitted;
        wasSubmitted = false;
        return tmp;
    }

}
