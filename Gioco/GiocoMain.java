package Gioco;


import Gioco.Personaggio.*;
import Gioco.Utils.GiocoUtils;
import java.util.ArrayList;
public class GiocoMain {
    public static void main(String[] args) {
        ArrayList<personaggio> personaggi=new ArrayList<>();

        personaggi.add(new guerriero("paolo",100,120));
        personaggi.add(new Mago("franci",19,346));

        for(personaggio p: personaggi){
            GiocoUtils.stampastatus(p);
            p.attacca();
            p.difendi();
            System.out.println();
        }

        
    }
    
}
