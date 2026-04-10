package tads.listas.encadeadas;

public class ListaDuplamenteEncadeadaOrdenada {

    private NoDuplo noInicial;
    private int tamanho;

    public void add(int num){

        NoDuplo novoNo = new NoDuplo(num);

        if (noInicial == null) noInicial = novoNo;
        else if (num < noInicial.valor){
            novoNo.prox = noInicial;
            noInicial.ant = novoNo;
            noInicial = novoNo;
        } else {

            NoDuplo atual = noInicial;

            while (atual.prox != null && atual.valor < num){
                atual = atual.prox;
            }

            novoNo.prox = atual.prox;
            novoNo.ant = atual;

            if (atual.prox != null) atual.prox.ant = novoNo;
            atual.prox = novoNo;

        }
        tamanho++;
    }

    public void remove(int num){

        if (noInicial == null) {
            System.out.println("Lista vazia, nada para remover");
            return;
        }

        NoDuplo atual = noInicial;

        while (atual != null && atual.valor != num){
            atual = atual.prox;
        }

        if (atual == null){
            System.out.println("Número não encontrado");
            return;
        }

        // Impede Exceção de Ponteiro nulo para o nó anterior caso o elemento seja o primeiro
        if (atual.ant != null) atual.ant.prox = atual.prox;
        else noInicial = atual.prox;

        if (atual.prox != null) atual.prox.ant = atual.ant;

        tamanho--;
    }

    boolean find(int num){

        if (noInicial == null) {
            System.out.println("Lista vazia, nada para procurar");
            return false;
        }

        NoDuplo atual = noInicial;

        while (atual != null){
            if (atual.valor == num) return true;
            atual = atual.prox;
        }

        return false;
    }

    boolean isEmpty(){
        return noInicial == null;
    }

    void print(){

        if (noInicial == null) {
            System.out.println("Lista vazia, nada para imprimir");
            return;
        }

        NoDuplo atual = noInicial;

        while (atual != null){
            System.out.printf("%d ", atual.valor);
            atual = atual.prox;
        }
        System.out.println();
    }

    void emptyList(){

        noInicial = null;
        tamanho = 0;
    }

    int size(){
        return tamanho;
    }
}
