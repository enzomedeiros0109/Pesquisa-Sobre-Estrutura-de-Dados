package analiseComparativa.comparacoes.listas;

import tads.listas.encadeadas.ListaDuplamenteEncadeada;
import tads.listas.estaticas.ListaEstatica;

public class EstaticaVsDuplaEncadeada {
    public static void main(String[] args) {

        int[] entradas = {
                10,
                100,
                1000,
                10000,
                100000
        };

        estatica(entradas);
        encadeada(entradas);
    }

    static void estatica(int[] entradas){

        System.out.println("\n--- LISTA ESTÁTICA ---\n");

        // Aquecimento JVM
        ListaEstatica aquecimento = new ListaEstatica(1000);
        for (int i = 0; i < 1000; i++) aquecimento.add(i);
        for (int i = 0; i < 1000; i++) aquecimento.remove(i);
        aquecimento = null;

        for (int entrada : entradas){

            System.out.println("ENTRADA: " + entrada + "\n");

            Runtime runtime = Runtime.getRuntime();

            estabilizarMemoria();
            long memoriaInicial = runtime.totalMemory() - runtime.freeMemory();
            long tempoInicial = System.nanoTime();

            ListaEstatica listaEstatica = new ListaEstatica(entrada);

            for (int i = 0; i < entrada; i++){
                listaEstatica.add(i);
            }

            long tempoFinal = System.nanoTime();
            estabilizarMemoria();
            long memoriaFinal = runtime.totalMemory() - runtime.freeMemory();

            long tempoTotal = tempoFinal - tempoInicial;
            long memoriaTotal = memoriaFinal - memoriaInicial;


            System.out.println("--- ADIÇÃO DE ELEMENTOS ---");
            System.out.println("Entradas: " + entrada);
            System.out.println("Tempo de execução (nanossegundos): " + tempoTotal);
            System.out.println("Consumo total de memória (Bytes): " + memoriaTotal);
            System.out.println("\n");

            estabilizarMemoria();
            memoriaInicial = runtime.totalMemory() - runtime.freeMemory();
            tempoInicial = System.nanoTime();

            for (int i = 0; i < entrada; i++){
                listaEstatica.remove(i);
            }

            tempoFinal = System.nanoTime();

            estabilizarMemoria();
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

    static void encadeada(int[] entradas) {

        System.out.println("\n--- LISTA DUPLAMENTE ENCADEADA ---\n");

        // Aquecimento JVM
        ListaDuplamenteEncadeada aquecimento = new ListaDuplamenteEncadeada();
        for (int i = 0; i < 1000; i++) aquecimento.add(i);
        for (int i = 0; i < 1000; i++) aquecimento.remove(i);
        aquecimento = null;

        for (int entrada : entradas) {

            System.out.println("ENTRADA: " + entrada + "\n");

            Runtime runtime = Runtime.getRuntime();

            estabilizarMemoria();
            long memoriaInicial = runtime.totalMemory() - runtime.freeMemory();
            long tempoInicial = System.nanoTime();

            ListaDuplamenteEncadeada listaEncadeada = new ListaDuplamenteEncadeada();

            for (int i = 0; i < entrada; i++) {
                listaEncadeada.add(i);
            }

            long tempoFinal = System.nanoTime();
            estabilizarMemoria();
            long memoriaFinal = runtime.totalMemory() - runtime.freeMemory();

            long tempoTotal = tempoFinal - tempoInicial;
            long memoriaTotal = memoriaFinal - memoriaInicial;


            System.out.println("--- ADIÇÃO DE ELEMENTOS ---");
            System.out.println("Entradas: " + entrada);
            System.out.println("Tempo de execução (nanossegundos): " + tempoTotal);
            System.out.println("Consumo total de memória (Bytes): " + memoriaTotal);
            System.out.println("\n");

            estabilizarMemoria();
            memoriaInicial = runtime.totalMemory() - runtime.freeMemory();
            tempoInicial = System.nanoTime();

            for (int i = 0; i < entrada; i++) {
                listaEncadeada.remove(i);
            }

            tempoFinal = System.nanoTime();

            estabilizarMemoria();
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

    static void estabilizarMemoria(){
        for (int i = 0; i < 5; i++){
            System.gc();
            try { Thread.sleep(50); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
    }
}
