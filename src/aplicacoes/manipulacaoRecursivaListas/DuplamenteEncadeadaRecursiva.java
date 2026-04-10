package aplicacoes.manipulacaoRecursivaListas;

import tads.listas.encadeadas.NoDuplo;

public class DuplamenteEncadeadaRecursiva {

    private NoDuplo noInicial;
    private int tamanho;

    void add(int num){

        NoDuplo novoNo = new NoDuplo(num);

        if (noInicial == null) noInicial = novoNo;
        else {

            NoDuplo atual = noInicial;

            while (atual.prox != null){
                atual = atual.prox;
            }

            atual.prox = novoNo;
            novoNo.ant = atual;

        }
        tamanho++;
    }

    void remove(int num){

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

    // RECURSIVIDADES

    boolean find(int num){
        return find(noInicial, num);
    }

    // Para avançar o proximo nó
    boolean find(NoDuplo noAtual, int num){
        if (noAtual == null) return false;
        if (noAtual.valor == num) return true;

        return find(noAtual.prox, num);
    }

    int countElements(){
        return countElements(noInicial);
    }

    int countElements(NoDuplo noAtual){
        int count = 0;
        if (noAtual == null) return count;
        count++;
        return count + countElements(noAtual.prox);
    }

    int sumElements(){
        return sumElements(noInicial);
    }

    int sumElements(NoDuplo noAtual){
        int sum = 0;
        if (noAtual == null) return sum;
        sum += noAtual.valor;
        return sum + sumElements(noAtual.prox);
    }

    DuplamenteEncadeadaRecursiva invertList() {
        invertList(noInicial, null);
        // Retorna a própria classe
        return this;
    }

    private NoDuplo invertList(NoDuplo noAtual, NoDuplo noAnterior) {
        if (noAtual == null) {
            noInicial = noAnterior;
            return noAnterior;
        }

        NoDuplo proximo = noAtual.prox;
        noAtual.prox = noAnterior;
        noAtual.ant = proximo;
        return invertList(proximo, noAtual);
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
