package aplicacoes.simulacaoAtendimento;

import tads.fila.FilaDinamica;

public class SimulacaoAtendimento {

    public static void main(String[] args) throws InterruptedException {

        FilaDinamica fila = new FilaDinamica();
        int numeroCliente = 4;

        // Simulando fila um pouco preenchida
        fila.enqueue(1);
        fila.enqueue(2);
        fila.enqueue(3);

        System.out.println("Fila atual: ");
        fila.print();

        do {

            //                          0.0 - 1.0       2000 -> 14999 milissegundos
            long timerClientes = (long) (Math.random() * 13000) + 2000;
            //                          0.0 - 1.0       10000 -> 29999 milissegundos
            long timerEspera = (long) (Math.random() * 20000) + 10000;

            if (Math.random() < 0.6){
                fila.enqueue(numeroCliente);
                System.out.println("Novo cliente chegou durante atendimento");
                numeroCliente++;
            }

            if (fila.isEmpty()){
                System.out.println("Fila vazia. À espera de novos clientes...");
                Thread.sleep(timerClientes);
                fila.enqueue(numeroCliente);
                numeroCliente++;
                System.out.println("Novo cliente na fila");
            }

            System.out.println("Atendendo cliente...");
            Thread.sleep(timerEspera);
            System.out.println("Cliente atendido");
            fila.dequeue();
            System.out.println("Fila atual: ");
            fila.print();
        } while (numeroCliente <= 11);

        System.out.println("\n\nFIM DO EXPEDIENTE");

        while (!fila.isEmpty()){
            long timerEspera = (long) (Math.random() * 20000) + 10000;
            System.out.println("Atendendo somente os clientes que já estavam na fila...");
            Thread.sleep(timerEspera);
            fila.dequeue();
            fila.print();
        }
    }
}
