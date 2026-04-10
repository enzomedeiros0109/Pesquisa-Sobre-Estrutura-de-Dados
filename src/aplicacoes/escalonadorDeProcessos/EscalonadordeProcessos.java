package aplicacoes.escalonadorDeProcessos;

import java.util.Scanner;

public class EscalonadordeProcessos {

    public static void main(String[] args){

        FilaDinamicaEsca escalonador = new FilaDinamicaEsca();
        Scanner input = new Scanner(System.in);

        while(true){
            System.out.println("\n--- Escalonador de Processos ---");
            System.out.println("1 - Adicionar Novo Processo");
            System.out.println("2 - Executar Processos Pendentes");
            System.out.println("3 - Encerrar Simulação");
            int opcao = input.nextInt();

            if(opcao == 1){
                System.out.println("Digite o nome do processo:");
                String nome = input.next();

                System.out.println("Digite a prioridade:");
                int prioridade = input.nextInt();

                System.out.println("Digite o tempo de execução em milissegundos (ex: 300):");
                int tempo = input.nextInt();

                escalonador.insercao(nome, prioridade, tempo);
                System.out.println("Processo '" + nome + "' inserido na fila de escalonamento.");
            }
            else if(opcao == 2){
                if(escalonador.isEmpty()){
                    System.out.println("A fila está vazia. Não há processos para executar.");
                } else {
                    System.out.println("\nIniciando processamento em lote:");
                    escalonador.remocao();
                }
            }
            else{
                break;
            }
        }
    }
}