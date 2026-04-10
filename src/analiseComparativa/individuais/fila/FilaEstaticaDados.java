package analiseComparativa.individuais.fila;

import tads.fila.FilaEstatica;

public class FilaEstaticaDados {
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
        System.out.println("\n--- FILA ESTÁTICA---\n");

        for (int entrada : entradas){

            System.out.println("ENTRADA: " + entrada + "\n");

            System.gc();

            Runtime runtime = Runtime.getRuntime();
            long memoriaInicial = runtime.totalMemory() - runtime.freeMemory();
            long tempoInicial = System.nanoTime();

            FilaEstatica filaEstatica = new FilaEstatica(entrada);

            for (int i = 0; i < entrada; i++){
                filaEstatica.enqueue(i);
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
                filaEstatica.dequeue();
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
