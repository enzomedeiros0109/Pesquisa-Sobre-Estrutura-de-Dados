package analiseComparativa.individuais.listas.encadeadas;

import tads.listas.encadeadas.ListaSimplesmenteEncadeadaOrdenada;

public class SimplesOrdenada {
    public static void main(String[] args) {
        int[] entradas = {
                10,
                100,
                1000,
                10000,
                100000
        };

        analisarDados(entradas);
    }

    static void analisarDados(int[] entradas){
        System.out.println("\n--- SIMPLESMENTE ENCADEADA ORDENADA ---\n");

        for (int entrada : entradas){

            System.out.println("ENTRADA: " + entrada + "\n");

            System.gc();

            Runtime runtime = Runtime.getRuntime();
            long memoriaInicial = runtime.totalMemory() - runtime.freeMemory();
            long tempoInicial = System.nanoTime();

            ListaSimplesmenteEncadeadaOrdenada listaEncadeada = new ListaSimplesmenteEncadeadaOrdenada();

            for (int i = 0; i < entrada; i++){
                listaEncadeada.add(i);
            }

            long tempoFinal = System.nanoTime();
            long memoriaFinal = runtime.totalMemory() - runtime.freeMemory();

            long tempoTotal = tempoFinal - tempoInicial;
            long memoriaTotal = memoriaFinal - memoriaInicial;


            System.out.println("--- ADIÇÃO DE ELEMENTOS ---");
            System.out.println("Entradas: " + entrada);
            System.out.println("Tempo de execução (nanossegundos): " + tempoTotal);
            System.out.println("Consumo total de memória (Bytes): " + memoriaTotal);
            System.out.println("\n");

            System.gc();

            memoriaInicial = runtime.totalMemory() - runtime.freeMemory();
            tempoInicial = System.nanoTime();

            for (int i = 0; i < entrada; i++){
                listaEncadeada.remove(i);
            }

            tempoFinal = System.nanoTime();
            memoriaFinal = runtime.totalMemory() - runtime.freeMemory();

            tempoTotal = tempoFinal - tempoInicial;
            memoriaTotal = memoriaFinal - memoriaInicial;

            System.out.println("--- REMOÇÃO DE ELEMENTOS ---");
            System.out.println("Entradas: " + entrada);
            System.out.println("Tempo de execução (nanossegundos): " + tempoTotal);
            System.out.println("Consumo total de memória (Bytes): " + memoriaTotal);
            System.out.println("\n\n");
        }
    }
}
