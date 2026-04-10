package aplicacoes.manipulacaoRecursivaListas;

import tads.listas.encadeadas.NoSimples;

public class SimplesmenteEncadeadaRecursiva {

    private NoSimples noInicial;
    private int tamanho = 0;

    void add(int num){

        NoSimples novoNoSimples = new NoSimples(num);

        // O proximo do novoNo recebe o noInicial, contendo todos os outros nós
        novoNoSimples.proxNo = noInicial;
        // O novo no agora é o noInicial, sendo o próximo nó sendo o noInicial anterior
        noInicial = novoNoSimples;
        tamanho++;
    }

    boolean remove(int num){

        // Lista vazia
        if (noInicial == null){
            System.out.println("Lista está vazia. Nada para remover");
            return false;
        }
        // Primeiro da lista
        else if (noInicial.valor == num){
            noInicial = noInicial.proxNo;
            tamanho--;
            return true;
        } else {

            NoSimples atualNoSimples = noInicial;

            // Enquanto houver elementos na lista e o valor do proximo elemento ser diferente do que se quer remover
            while (atualNoSimples.proxNo != null && atualNoSimples.proxNo.valor != num){
                atualNoSimples = atualNoSimples.proxNo;
            }

            // Se o valor a ser removido é o valor do próximo Nó
            if (atualNoSimples.proxNo != null){

                atualNoSimples.proxNo = atualNoSimples.proxNo.proxNo;
                tamanho--;
                return true;
            }
        }
        return false;
    }

    // RECURSIVIDADES

    boolean find(int num){
        return find(noInicial, num);
    }

    // Para avançar o proximo nó
    boolean find(NoSimples noAtual, int num){
        if (noAtual == null) return false;
        if (noAtual.valor == num) return true;

        return find(noAtual.proxNo, num);
    }

    int countElements(){
        return countElements(noInicial);
    }

    int countElements(NoSimples noAtual){
        int count = 0;
        if (noAtual == null) return count;
        count++;
        return count + countElements(noAtual.proxNo);
    }

    int sumElements(){
        return sumElements(noInicial);
    }

    int sumElements(NoSimples noAtual){
        int sum = 0;
        if (noAtual == null) return sum;
        sum += noAtual.valor;
        return sum + sumElements(noAtual.proxNo);
    }

    SimplesmenteEncadeadaRecursiva invertList() {
        invertList(noInicial, null);
        // Retorna a própria classe
        return this;
    }

    private NoSimples invertList(NoSimples noAtual, NoSimples noAnterior) {
        if (noAtual == null) {
            noInicial = noAnterior;
            return noAnterior;
        }

        NoSimples proximo = noAtual.proxNo;
        noAtual.proxNo = noAnterior;
        return invertList(proximo, noAtual);
    }

    void print(){

        NoSimples noSimplesAtual = noInicial;

        if (noInicial == null && tamanho == 0){
            System.out.println("Lista vazia");
        } else {
            while (noSimplesAtual != null){
                System.out.print(noSimplesAtual.valor + " ");
                noSimplesAtual = noSimplesAtual.proxNo;
            }
        }
    }

    boolean isEmpty(){
        if (noInicial == null){
            return true;
        }
        return false;
    }

    void emptyList(){
        noInicial = null;
        tamanho = 0;
    }

    int size(){
        return tamanho;
    }
}
