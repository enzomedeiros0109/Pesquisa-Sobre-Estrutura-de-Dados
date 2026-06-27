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

        // Aquecimento JVM
        ListaSimplesmenteEncadeadaOrdenada aquecimento = new ListaSimplesmenteEncadeadaOrdenada();
        for (int i = 0; i < 1000; i++) aquecimento.add(i);
        for (int i = 0; i < 1000; i++) aquecimento.remove(i);
        aquecimento = null;

        for (int entrada : entradas){

            System.out.println("ENTRADA: " + entrada + "\n");

            Runtime runtime = Runtime.getRuntime();

            estabilizarMemoria();
            long memoriaInicial = runtime.totalMemory() - runtime.freeMemory();
            long tempoInicial = System.nanoTime();

            ListaSimplesmenteEncadeadaOrdenada listaEncadeada = new ListaSimplesmenteEncadeadaOrdenada();

            for (int i = 0; i < entrada; i++){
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

            for (int i = 0; i < entrada; i++){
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
