package Tasks.HigherDataStructures.Knoten;

import java.util.ArrayList;

public class Knoten {
    private Integer wert;
    private Knoten naechster;
    private static Knoten kopf = new Knoten(null);

    public Knoten(int wert){
        this.wert = wert;
        naechster = null;

    }
    private Knoten(Integer wert){
        this.wert = wert;
        naechster = null;

    }
    
    
    public static void durchlaufe(){
        Knoten aktuell = kopf;
        while(aktuell != null){

            aktuell = aktuell.naechster;
        }
    }

    public static int calcSum(){
        Knoten aktuell = kopf;
        int sum = 0;
        while(aktuell != null){
            if(aktuell.wert != null){
                sum += aktuell.wert;
            }
            aktuell = aktuell.naechster;
        }

        return sum;
    }

    public void einfuegenVorne(int w){
        Knoten neu = new Knoten(w);
        kopf.naechster = neu;
        neu.naechster = kopf.naechster;
    }

    public void einfuegen(Knoten knoten){
        Knoten aktuell = kopf;
        while (aktuell.naechster != null) {
            aktuell = aktuell.naechster;
        }


        aktuell.naechster = knoten;
    }

    public int wert(){
        return this.wert;
    }

    public Knoten loesche(Knoten kopf, int x){
        if(kopf == null){
            return kopf;
        }
        if(kopf.wert == x){
            return kopf.naechster;
        }
        Knoten vorher = kopf;
        
        while(vorher.naechster != null && vorher.naechster.wert != x){
            vorher = vorher.naechster;
        }
        
        if(vorher.naechster != null){
            vorher.naechster = vorher.naechster.naechster;
        }
        return kopf;
    }
    
}

