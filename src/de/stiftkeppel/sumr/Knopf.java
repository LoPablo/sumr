package de.stiftkeppel.sumr;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Knopf {

    private boolean wasPressed = false;
    private JButton button;

    public Knopf(int breite, int hoehe, int xPosition, int yPosition, String text) {
        if (Bildschirm.mainWindow == null) {
            System.out.println("Kein de.stiftkeppel.sumr.Bildschirm gefunden.");
            return;
        } else {
            button = new JButton(text);
            button.setSize(breite, hoehe);
            ActionListener actionListener = new ActionListener() {

                @Override
                public void actionPerformed(ActionEvent e) {
                    wasPressed = true;
                }
            };
            button.addActionListener(actionListener);
            Bildschirm.mainWindow.panel.add(button);
            button.setLocation(xPosition, yPosition);


        }


    }

    public Knopf(int breite, int hoehe, String text) {
       this(breite, hoehe, 0, 0, text);
    }

    public void setzePosition(int xPosition, int yPosition){
        button.setLocation(xPosition,yPosition);
    }

    public boolean wurdeGedrueckt() {
        boolean pressed = wasPressed;
        wasPressed = false;
        return pressed;
    }

}
