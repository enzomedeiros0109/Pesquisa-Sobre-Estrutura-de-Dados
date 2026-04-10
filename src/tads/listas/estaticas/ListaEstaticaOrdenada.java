package tads.listas.estaticas;

public class ListaEstaticaOrdenada {

    private Integer[] lista;
    private int qntdElementos;

    public ListaEstaticaOrdenada(int capacidade) {

        lista = new Integer[capacidade];
        qntdElementos = 0;
    }

    public void add(int num){
        if (qntdElementos == lista.length){
            System.out.println("Lista cheia.");
            return;
        }
        int pos = qntdElementos;
        for (int i = 0; i < qntdElementos; i++){
            if (lista[i] > num){
                pos = i;
                break;
            }
        }

        // Começa do final e vai copiando os número no indice - 1.
        for (int i = qntdElementos; i > pos; i--){
            lista[i] = lista[i - 1];
        }

        lista[pos] = num;
        qntdElementos++;
    }
    public void remove(int num) {
        if (qntdElementos == 0){
            System.out.println("Lista vazia. Nada para remover");
            return;
        } else {
            for (int i = 0; i < qntdElementos; i++) {
                if (lista[i] == num) {
                    // A partir do indice do numero a ser removido, o indice recebe o proximo, o proximo indice recebe o proximo dele mesmo, removendo o num
                    for (int j = i; j < qntdElementos - 1; j++) {
                        lista[j] = lista[j + 1];
                    }
                    lista[qntdElementos - 1] = null; // deixa o ultimo indice nulo
                    qntdElementos--;
                    break;
                }
            }
        }
    }

    boolean find(Integer num){

        // Percorre por todos os elementos não nulos da lista
        for (int i = 0; i < qntdElementos; i++) {
            if (lista[i] == num) return true;
        }
        return false;
    }

    boolean isEmpty(){
        if (qntdElementos == 0) return true;
        return false;
    }

    boolean isFull(){
        if (qntdElementos == lista.length) return true;
        return false;
    }

    void print(){
        if (lista[0] == null) System.out.println("Lista vazia. Nada para imprimir.");
        else{
            for (int i = 0; i < qntdElementos; i++){
                System.out.printf("%d ", lista[i]);
            }
        }
        System.out.println();
    }

    void emptyList() {
        for (int i = 0; i < qntdElementos; i++) lista[i] = null;
        qntdElementos = 0;
    }

}
