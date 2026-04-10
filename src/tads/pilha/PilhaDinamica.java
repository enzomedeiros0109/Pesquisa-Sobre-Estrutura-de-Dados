package tads.pilha;

public class PilhaDinamica {

    private static class Pilha {

        int value;
        Pilha down;

        public Pilha(int value){
            this.value = value;
        }
    }


    private Pilha top;
    private int size = 0;

    public void inserir(int value){
        Pilha nova = new Pilha(value);
        nova.down = top;
        top = nova;
        size++;
    }

    public void esvaziar(){
        top = null;
        size = 0;
    }

    public boolean isEmpty(){
        return size == 0;
    }


    public boolean isFull(){
        return false;
    }

    public int remover(){
        if(isEmpty()){
            System.out.println("A pilha esta vazia");
            return -1;
        }else{
            int valorRemovido = top.value;
            top = top.down;
            size--;
            return valorRemovido;
        }
    }

    public int peek(){
        if (isEmpty()){
            System.out.println("Pilha vazia");
            return -1;
        } else {
            return top.value;
        }
    }

    public boolean busca(int num){
        Pilha temporario = top;
        while (temporario != null){
            if (temporario.value == num){
                return true;
            }
            temporario = temporario.down;
        }
        return false;
    }

    public void mostrar(){
        if(isEmpty()){
            System.out.println("Pilha vazia");
        }else{
            Pilha temporario = top;
            while(temporario != null){
                System.out.println(temporario.value);
                temporario = temporario.down;
            }
        }
    }
}