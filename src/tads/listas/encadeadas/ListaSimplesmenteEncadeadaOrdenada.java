package tads.listas.encadeadas;

public class ListaSimplesmenteEncadeadaOrdenada {

    private NoSimples noInicial;
    private int tamanho = 0;

    public void add(int num){

        NoSimples novoNo = new NoSimples(num);

        // Caso a lista esteja vazia
        if (noInicial == null){
            noInicial = novoNo;
        }
        // Caso o valor seja menor que o primeiro
        else if (num < noInicial.valor) {
            novoNo.proxNo = noInicial;
            noInicial = novoNo;
        }
        else {
            NoSimples atualNoSimples = noInicial;

            // Percorre a lista até que o valor do próximo Nó e impede que ele seja nulo
            while (atualNoSimples.proxNo != null && atualNoSimples.proxNo.valor < novoNo.valor){
                atualNoSimples = atualNoSimples.proxNo;
            }

            novoNo.proxNo = atualNoSimples.proxNo;
            atualNoSimples.proxNo = novoNo;
        }
        tamanho++;
    }

    public boolean remove(int num){

        // Lista vazia
        if (noInicial == null && tamanho == 0){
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

            // Enquanto houver elementos na lista e o valor do proximo elemento ser menor que o vai ser removido
            while (atualNoSimples.proxNo != null && atualNoSimples.proxNo.valor < num){
                atualNoSimples = atualNoSimples.proxNo;
            }

            // Se o valor a ser removido é o valor do próximo Nó
            if (atualNoSimples.proxNo != null && atualNoSimples.proxNo.valor == num){

                atualNoSimples.proxNo = atualNoSimples.proxNo.proxNo;
                tamanho--;
                return true;
            }
        }
        return false;
    }

    boolean find(int num){

        NoSimples noSimplesAtual = noInicial;
        if (noSimplesAtual == null) return false;
        if (noSimplesAtual.valor == num) return true;

        while (noSimplesAtual.proxNo != null && noSimplesAtual.proxNo.valor < num){
            noSimplesAtual = noSimplesAtual.proxNo;

        }
        if (noSimplesAtual.proxNo != null && noSimplesAtual.proxNo.valor == num) return true;

        return false;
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
