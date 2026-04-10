package tads.pilha;

public class PilhaEstatica {

    private int[] pilha;
    private int top;

    public PilhaEstatica(int size){
        pilha = new int[size];
        top = -1;
    }

    public boolean isEmpty(){
        return top == -1;
    }

    public boolean isFull(){
        return top == pilha.length - 1;
    }

    public int peek(){
        if (isEmpty()){
            System.out.println("Pilha vazia");
            return 0;
        } else {
            return pilha[top];
        }
    }

    public void push(int x){
        if (isFull()){
            System.out.println("Esta cheia");
        } else {
            top += 1;
            pilha[top] = x;
        }
    }

    public int pop(){
        if (isEmpty()){
            System.out.println("Pilha vazia");
            return 0;
        } else {
            top -= 1;
            return pilha[top + 1];
        }
    }

    public int size(){
        return top + 1;
    }

    public void mostrar(){
        if (isEmpty()){
            System.out.println("Pilha vazia. Nada para imprimir.");
            return;
        }
        for (int i = top; i >= 0; i--){
            System.out.println(pilha[i]);
        }
    }

    public void esvaziar(){
        top = -1;
    }
}