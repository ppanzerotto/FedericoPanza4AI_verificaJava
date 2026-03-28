package Gioco.Personaggio;

public abstract class personaggio {
    protected String nome;
    protected int livello;
    protected int PuntiVita;


    public personaggio(String nome, int livello, int PuntiVita){
        this.nome=nome;
        this.livello=livello;
        this.PuntiVita=PuntiVita;
    }

    public abstract void attacca();
    public abstract void difendi();

    public String getNome(){
        return nome;
    }

    public int getLivello(){
        return livello;
    }

    public int getPuntiVita(){
        return PuntiVita;
    }
    
}
