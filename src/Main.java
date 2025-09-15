import de.stiftkeppel.sumr.*;

import java.awt.*;

public class Main {
    public static void main(String[] args) {
        Bildschirm win = new Bildschirm(700,700,"lol");
        Knopf button = new Knopf(100,100,100,100,"lol");
        Textfeld text = new Textfeld(100,100,100,100);
        Tastatur tasti = new Tastatur();
        Maus maus = new Maus();
        Buntstift stif = new Buntstift();
        stif.setzeFarbe(Color.GREEN);
        stif.bewegeBis(100,30);
        stif.runter();
        stif.dreheBis(45);
        stif.setzeBreite(4);
        win.loescheAlles();
        while (true) {

            win.loescheAlles();

            for (int i = 0; i <= 700; i+=50){
                for (int j = 0; j <= 700; j+=50){
                    stif.bewegeBis(i,j);
                    stif.runter();

                    stif.dreheUm(i);

                    stif.bewegeUm(10);

                    stif.zeichneKreis(30);
                    stif.hoch();
                }

            }




            //stif.schreibeText("lol");

            if (button.wurdeGedrueckt()) System.out.println("lol");

            if (tasti.wurdeTasteGedrueckt(Tastatur.BesondereTasten.ENTER)){
                System.out.println("lolaaaaaa");
            }

            if (maus.istLinkeTasteGedrueckt()){
                System.out.println("lolgggggg");
            }

            if (maus.istRechteTasteGedrueckt()){
                System.out.println("lolrrrrr");
            }

            if (text.wurdeBestaetigt()){
                System.out.println(text.holeText());
            }

            win.zeichneAlles();
        }

    }
}