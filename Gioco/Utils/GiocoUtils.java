package Gioco.Utils;
import Gioco.Personaggio.personaggio;

public class GiocoUtils {
    public static void stampastatus(personaggio p) {
        System.out.println("condizioni personaggio");
        System.out.println("nome: "+ p.getNome());
        System.out.println("livello: "+ p.getLivello());
        System.out.println("puntivita: "+ p.getPuntiVita());
        System.out.println("\n");

        
    }
    
}
