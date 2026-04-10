package analiseComparativa.comparacoes.listas;

import tads.fila.FilaDinamica;
import tads.listas.encadeadas.ListaSimplesmenteEncadeada;
import tads.listas.estaticas.ListaEstatica;

public class EstaticaVsSimplesEncadeada {
    public static void main(String[] args) {

        int[] entradas = {
                10,
                100,
                1000,
                10000,
                100000
        };

        estatica(entradas);
        dinamica(entradas);
    }

    static void estatica(int[] entradas){

        System.out.println("\n--- LISTA ESTÁTICA ---\n");

        for (int entrada : entradas){

            System.out.println("ENTRADA: " + entrada + "\n");

            System.gc();

            Runtime runtime = Runtime.getRuntime();
            long memoriaInicial = runtime.totalMemory() - runtime.freeMemory();
            long tempoInicial = System.nanoTime();

            ListaEstatica listaEstatica = new ListaEstatica(entrada);

            for (int i = 0; i < entrada; i++){
                listaEstatica.add(i);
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
                listaEstatica.remove(i);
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

    static void dinamica(int[] entradas) {

        System.out.println("\n--- LISTA SIMPLESMENTE ENCADEADA ---\n");

        for (int entrada : entradas) {

            System.out.println("ENTRADA: " + entrada + "\n");

            System.gc();

            Runtime runtime = Runtime.getRuntime();
            long memoriaInicial = runtime.totalMemory() - runtime.freeMemory();
            long tempoInicial = System.nanoTime();

            ListaSimplesmenteEncadeada listaDinamica = new ListaSimplesmenteEncadeada();

            for (int i = 0; i < entrada; i++) {
                listaDinamica.add(i);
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

            for (int i = 0; i < entrada; i++) {
                listaDinamica.remove(i);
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
