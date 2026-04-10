package tads.fila;

public class FilaEstatica {

    int[] fila;
    int head;
    int tail;
    int size;

    public FilaEstatica(int capacity) {

        fila = new int[capacity];

        head = 0;
        tail = 0;
        size = 0;
    }

    // Add
    public void enqueue(int num){
        if(isFull()){
            System.out.println("Fila cheia.");
            return;
        }

        fila[tail] = num;
        tail++;
        size++;
    }

    // Remove
    public void dequeue(){
        if(isEmpty()){
            System.out.println("Fila vazia. nada para remover");
            return;
        }

        // Index para temp[]
        int j = 0;
        int[] temp = new int[size - 1];
        for (int i = 1; i < size; i++){
            temp[j] = fila[i];
        }
        fila = temp;
        tail--;
        size--;
    }

    public boolean find(int num){

        if (isEmpty()){
            System.out.println("Lista vazia. Nada para achar");
            return false;
        }

        for (int number : fila){
            return number == num;
        }
        return false;
    }

    public boolean isEmpty(){
        return tail == 0;
    }

    public boolean isFull(){
        return size == fila.length;
    }

    public void print(){
        if (isEmpty()){
            System.out.println("Lista vazia. Nada para imprimir");
            return;
        }
        for (int i = 0; i < size; i++){
            System.out.printf("%d° - %d | ", i + 1, fila[i]);
        }
    }

    public void emptyList(){
        fila = null;
        head = 0;
        tail = 0;
        size = 0;
    }
}
