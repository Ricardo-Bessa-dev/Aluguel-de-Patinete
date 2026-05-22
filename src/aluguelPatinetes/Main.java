package aluguelPatinetes;

import java.util.Scanner;

import aluguelPatinetes.exception.BateriaFracaException;
import aluguelPatinetes.exception.VeiculoOcupadoException;
import aluguelPatinetes.operacional.Aluguel;
import aluguelPatinetes.operacional.Patinete;
import aluguelPatinetes.operacional.Usuario;

public class Main {
    public static void main(String args[]) {

        Scanner scan = new Scanner(System.in);
        int op = 1;

        while(op != 0){
            System.out.println("\n--- Aluguel de Patinetes ---");
            System.out.println("1. Destravamento com sucesso");
            System.out.println("2. Bateria fraca");
            System.out.println("3. Patinete ocupado por outra pessoa");
            System.out.println("4. Usuario com viagem aberta");
            System.out.println("0. Sair");
            System.out.print("-> Escolha: ");
            op = scan.nextInt();

            switch (op) {
                case 1:
                    testarAluguel(new Usuario("Wild Barreto"), new Patinete(1, 50), false);
                    break;
                case 2:
                    testarAluguel(new Usuario("Wild Barreto"), new Patinete(1, 1), false);
                    break;
                case 3:
                    Patinete patineteOcupado = new Patinete(2, 50);
                    patineteOcupado.setEmUso(true);
                    testarAluguel(new Usuario("Ricardo Bessa"), patineteOcupado, false);
                    break;
                case 4:
                    testarAluguel(new Usuario("Wild Barreto"), new Patinete(1, 80), true);
                    break;
                case 0:
                    System.out.println("Programa Finalizado!");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        }
    }

    public static void testarAluguel(Usuario usuario, Patinete patinete, boolean viagemAberta){
        Aluguel aluguel = new Aluguel();
        usuario.setViagemAberta(viagemAberta);

        System.out.println("\nUsuario: " + usuario.getNome());
        System.out.println("Bateria: " + patinete.getBateria() + "%");
        System.out.println("Patinete em uso: " + patinete.getEmUso());
        System.out.println("Viagem aberta: " + usuario.getViagemAberta());

        try{
            aluguel.destravar(usuario, patinete);
        }catch(BateriaFracaException | VeiculoOcupadoException e){
            System.out.println(e.getMessage());
        }

        System.out.println("Cronometro rodando: " + aluguel.getCronometroRodando());
    }
}
