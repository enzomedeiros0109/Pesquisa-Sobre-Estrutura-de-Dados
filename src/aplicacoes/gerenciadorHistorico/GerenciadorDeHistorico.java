package aplicacoes.gerenciadorHistorico;

import java.util.Scanner;


public class GerenciadorDeHistorico {
    /*

    Gerenciador de Hist´orico (Pilha) Simular o funcionamento dos bot˜oes
    “voltar” e “avan¸car” de um navegador web.

     */

    public static void main(String[] args){

        PilhaDinamica historicoVoltar = new PilhaDinamica();
        PilhaDinamica historicoAvancar = new PilhaDinamica();
        String paginaAtual = "Teste";

        Scanner input = new Scanner(System.in);

        while(true){
            System.out.println("1 - Avançar\n2 - Voltar\n3 - Visitar Novo Site\n4 - Encerrar Programa");
            int opcao = input.nextInt();

            if(opcao == 1){ // avancar
                if(historicoAvancar.isEmpty()){
                    System.out.println("Não ha mais paginas para avancar");
                }else{
                    historicoVoltar.inserir(paginaAtual);
                    paginaAtual = historicoAvancar.peek();
                    historicoAvancar.remover();
                    System.out.println("Voce Avancou uma pagina\nPagina Atual: " + paginaAtual);
                }

            }
            else if(opcao == 2){ // voltar
                if(historicoVoltar.isEmpty()){
                    System.out.println("Nao ha mais paginas para voltar");
                }else{
                    historicoAvancar.inserir(paginaAtual);
                    paginaAtual = historicoVoltar.peek();
                    historicoVoltar.remover();
                    System.out.println("Voce voltou uma pagina\nPagina Atual: " + paginaAtual);
                }

            }else if(opcao == 3){
                historicoVoltar.inserir(paginaAtual);
                System.out.println("Digite o URL que voce deseja visitar");
                paginaAtual = input.next();
                historicoAvancar.esvaziar();
            }
            else{
                break;
            }

        }


    }


}
