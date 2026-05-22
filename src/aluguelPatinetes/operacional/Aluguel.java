package aluguelPatinetes.operacional;

import aluguelPatinetes.exception.BateriaFracaException;
import aluguelPatinetes.exception.VeiculoOcupadoException;

public class Aluguel {
    private boolean cronometroRodando = false;

    public void destravar(Usuario usuario, Patinete patinete) throws BateriaFracaException, VeiculoOcupadoException{
        System.out.println("Tentando destravar o patinete " + patinete.getId() + " para " + usuario.getNome() + "...");

        if(patinete.getBateria() < 20){
            throw new BateriaFracaException("ERRO: bateria fraca (" + patinete.getBateria() + "%). Cronometro nao iniciado.");
        }

        if(patinete.getEmUso() || usuario.getViagemAberta()){
            throw new VeiculoOcupadoException("ERRO: existe viagem em aberto ou patinete ocupado. Cronometro nao iniciado.");
        }

        patinete.setEmUso(true);
        usuario.setViagemAberta(true);
        iniciarCronometro();
        System.out.println("Patinete destravado. Cronometro iniciado.");
    }

    public void finalizar(Usuario usuario, Patinete patinete){
        patinete.setEmUso(false);
        usuario.setViagemAberta(false);
        cronometroRodando = false;
        System.out.println("Aluguel finalizado.");
    }

    private void iniciarCronometro(){
        this.cronometroRodando = true;
    }

    public boolean getCronometroRodando(){
        return this.cronometroRodando;
    }
}
