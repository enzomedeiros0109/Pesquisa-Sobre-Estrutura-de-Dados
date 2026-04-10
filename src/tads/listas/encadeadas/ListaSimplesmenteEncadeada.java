package tads.listas.encadeadas;

public class ListaSimplesmenteEncadeada {

    private NoSimples noInicial;
    private int tamanho = 0;

    public void add(int num){

        NoSimples novoNoSimples = new NoSimples(num);

        // O proximo do novoNo recebe o noInicial, contendo todos os outros nós
        novoNoSimples.proxNo = noInicial;
        // O novo no agora é o noInicial, sendo o próximo nó sendo o noInicial anterior
        noInicial = novoNoSimples;
        tamanho++;
    }

    public boolean remove(int num){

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
