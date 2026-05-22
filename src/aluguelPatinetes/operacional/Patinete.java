package aluguelPatinetes.operacional;

public class Patinete {
    private int id;
    private int bateria;
    private boolean emUso;

    public Patinete(int id, int bateria){
        this.id = id;
        this.bateria = bateria;
        this.emUso = false;
    }

    public int getId(){
        return this.id;
    }

    public int getBateria(){
        return this.bateria;
    }

    public void setBateria(int bateria){
        this.bateria = bateria;
    }

    public boolean getEmUso(){
        return this.emUso;
    }

    public void setEmUso(boolean emUso){
        this.emUso = emUso;
    }
}
