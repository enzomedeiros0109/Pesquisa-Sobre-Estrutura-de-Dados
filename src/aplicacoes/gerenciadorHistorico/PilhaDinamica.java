package aplicacoes.gerenciadorHistorico;

public class PilhaDinamica {

    private static class pilha{

        String url;
        pilha down;

        public pilha(String url){
            this.url = url;

        }
    }

    pilha top;
    int size = 0;

    public void inserir(String url){
        pilha nova = new pilha(url);
        nova.down = top;
        top = nova;
        size++;
    }

    public void esvaziar(){
        top = null;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public void remover(){
        if(isEmpty()){
            System.out.println("A pilha esta vazia");
        }else{
            top = top.down;
            size--;
        }
    }

    public String peek(){
        return top.url;
    }

    public void mostrar(){
        if(isEmpty()){
            System.out.println("Lista vazia");
        }else{
            pilha temporario = top;
            while(temporario != null){
                System.out.println(temporario.url);
                temporario = temporario.down;
            }
        }

    }

}
