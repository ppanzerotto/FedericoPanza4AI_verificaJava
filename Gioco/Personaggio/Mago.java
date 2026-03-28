package Gioco.Personaggio;

public class Mago extends personaggio {
    public Mago(String nome, int livello, int PuntiVita){
        super(nome,livello,PuntiVita);
    }
    @Override
    public void attacca(){
        System.out.println(nome+" possiede la palla di neve magica");
    }

    @Override
    public void difendi(){
        System.out.println(nome+" possiede la pozione curatrice");
    }
    
}
