package tads.fila;

public class FilaDinamica {

    private static class No {

        int value;
        No proximo;

        No(int valor) {
            this.value = valor;
        }
    }

    No head;
    No tail;
    int size = 0;

    public boolean isEmpty(){
        return size == 0;
    }

    public void enqueue(int value){
        No nova = new No(value);
        if(isEmpty()){
            tail = nova;
            head = nova;
            size++;
        } else {
            tail.proximo = nova;
            tail = nova;
            size++;
        }
    }

    public void dequeue(){
        if(isEmpty()){
            System.out.println("Fila vazia. Nada para remover.");
        } else {
            head = head.proximo;
            size--;

            if(isEmpty()){
                tail = null;
            }
        }
    }

    public boolean find(int value){
        No temporario = head;

        while(temporario != null){
            if(temporario.value == value){
                return true;
            }
            temporario = temporario.proximo;
        }
        return false;
    }

    public void print(){
        if(isEmpty()){
            System.out.println("Fila vazia.");
        } else {
            No temporario = head;
            while(temporario != null){
                System.out.println(temporario.value);
                temporario = temporario.proximo;
            }
        }
    }

    public void emptyList(){
        head = null;
        tail = null;
        size = 0;
    }
}