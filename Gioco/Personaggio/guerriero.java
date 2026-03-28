package Gioco.Personaggio;

public class guerriero extends personaggio {

    public guerriero(String nome, int livello, int PuntiVita){
        super(nome,livello,PuntiVita);
    }
    @Override
    public void attacca(){
        System.out.println(nome+" possiede la spada");
    }

    @Override
    public void difendi(){
        System.out.println(nome+" possiede lo scudo");
    }

}
