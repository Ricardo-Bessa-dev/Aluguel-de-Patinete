package aluguelPatinetes.operacional;

public class Usuario {
    private String nome;
    private boolean viagemAberta;

    public Usuario(String nome){
        this.nome = nome;
        this.viagemAberta = false;
    }

    public String getNome(){
        return this.nome;
    }

    public boolean getViagemAberta(){
        return this.viagemAberta;
    }

    public void setViagemAberta(boolean viagemAberta){
        this.viagemAberta = viagemAberta;
    }
}
