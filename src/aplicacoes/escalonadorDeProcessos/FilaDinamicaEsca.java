package aplicacoes.escalonadorDeProcessos;
/*
(c) Escalonador de Processos (Fila de Prioridade) Simular execu¸c˜ao de pro-
cessos onde cada processo possui prioridade e tempo de execu¸c˜ao.
 */

public class FilaDinamicaEsca {


    private static class processo {

        String nome;
        int prioridade;
        int tempo;

        processo proximo;

        public processo(String nome, int prioridade, int tempo) {
            this.nome = nome;
            this.prioridade = prioridade;
            this.tempo = tempo;
            this.proximo = null;
        }
    }

    processo head;
    int size = 0;


    public boolean isEmpty(){
        return size == 0;
    }

    public void insercao(String nome, int prioridade, int tempo){
        processo novo = new processo(nome,prioridade,tempo);

        if (head == null || prioridade < head.prioridade) {
            novo.proximo = head;
            head = novo;
        }
        else{
            processo temporario = head;

            while(temporario.proximo!=null && temporario.proximo.prioridade <= prioridade){
                temporario = temporario.proximo;
            }
            novo.proximo = temporario.proximo;
            temporario.proximo = novo;
        }
        size++;

    }

    public void remocao(){
        if (head == null) {
            System.out.println("Nenhum processo na fila de escalonamento.");
            return;
        }

        while (head != null) {
            processo atual = head;
            System.out.println("Executando: " + atual.nome + " | Prioridade: " + atual.prioridade + " | Tempo: " + atual.tempo + "ms");

            head = head.proximo;
            size--;
        }
        System.out.println("Escalonamento concluído.");
    }

}
