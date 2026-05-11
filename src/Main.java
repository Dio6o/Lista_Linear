import java.util.Random;

public class Main {

    public static void main(String[] args) {
        Random rand = new Random();
        FilaAviao filaPouso1 = new FilaAviao();
        FilaAviao filaPouso2 = new FilaAviao();
        FilaAviao filaDecol1 = new FilaAviao();
        FilaAviao filaDecol2 = new FilaAviao();

        int proxIdPouso = 1;
        int nextIdDecol = 2;
        int totalPousados = 0;
        int totalDecolados = 0;
        int totalEmergencia = 0;
        int somaTempoPouso = 0;
        int somaTempoDecol = 0;
        int t = 1;
        int totalTempo = 15; //Total de tempo de execução/ciclos do programa

        while (t <= totalTempo) {
            System.out.println("\n Tempo: " + t + " ");

            int novosPouso = rand.nextInt(3);
            int novosDecol = rand.nextInt(3);

            int i = 0;
            while (i < novosPouso) {
                int combustivel = rand.nextInt(20) + 1; // Seleciona uma quantidade aleatória de combustivel
                Aviao a = new Aviao(proxIdPouso, combustivel, t);
                proxIdPouso += 2;
                if (filaPouso1.tamanho() <= filaPouso2.tamanho()) {
                    filaPouso1.enqueue(a);
                    System.out.println("Pouso, ID" + a.getId() + " -> Fila Pouso 1, combustível:" + combustivel);
                } else {
                    filaPouso2.enqueue(a);
                    System.out.println("Pouso, ID" + a.getId() + " -> Fila Pouso 2, combustível:" + combustivel);
                }
                i++;
            }

            i = 0;
            while (i < novosDecol) {
                Aviao a = new Aviao(nextIdDecol, -1, t);
                nextIdDecol += 2;
                if (filaDecol1.tamanho() <= filaDecol2.tamanho()) {
                    filaDecol1.enqueue(a);
                    System.out.println("Decolagem, ID" + a.getId() + " -> Fila Decolagem 1");
                } else {
                    filaDecol2.enqueue(a);
                    System.out.println("Decolagem, ID" + a.getId() + " -> Fila Decolagem 2");
                }
                i++;
            }

            filaPouso1.decrementarCombustivel();
            filaPouso2.decrementarCombustivel();

            System.out.print("Pista 1: ");
            if (filaPouso1.temEmergencia()) {
                Aviao a = filaPouso1.dequeEmergencia();
                totalPousados++;
                totalEmergencia++;
                somaTempoPouso += (t - a.getTempoEntrada());
                System.out.println("Pouso Emergência -> ID" + a.getId() + " (combustível:" + a.getCombustivel() + ")");
            } else if (!filaPouso1.vazia() && (filaPouso1.tamanho() >= filaDecol1.tamanho() || filaDecol1.vazia())) {
                Aviao a = filaPouso1.dequeue();
                totalPousados++;
                somaTempoPouso += (t - a.getTempoEntrada());
                System.out.println("Pouso -> ID" + a.getId());
            } else if (!filaDecol1.vazia()) {
                Aviao a = filaDecol1.dequeue();
                totalDecolados++;
                somaTempoDecol += (t - a.getTempoEntrada());
                System.out.println("Decolagem -> ID" + a.getId());
            } else if (!filaPouso1.vazia()) {
                Aviao a = filaPouso1.dequeue();
                totalPousados++;
                somaTempoPouso += (t - a.getTempoEntrada());
                System.out.println("Pouso -> ID" + a.getId());
            } else {
                System.out.println("espera");
            }

            System.out.print("Pista 2: ");
            if (filaPouso2.temEmergencia()) {
                Aviao a = filaPouso2.dequeEmergencia();
                totalPousados++;
                totalEmergencia++;
                somaTempoPouso += (t - a.getTempoEntrada());
                System.out.println("Pouso Emergência -> ID" + a.getId() + " (combustível: " + a.getCombustivel() + ")");
            } else if (!filaPouso2.vazia() && (filaPouso2.tamanho() >= filaDecol2.tamanho() || filaDecol2.vazia())) {
                Aviao a = filaPouso2.dequeue();
                totalPousados++;
                somaTempoPouso += (t - a.getTempoEntrada());
                System.out.println("Pouso -> ID" + a.getId());
            } else if (!filaDecol2.vazia()) {
                Aviao a = filaDecol2.dequeue();
                totalDecolados++;
                somaTempoDecol += (t - a.getTempoEntrada());
                System.out.println("Decolagem -> ID" + a.getId());
            } else if (!filaPouso2.vazia()) {
                Aviao a = filaPouso2.dequeue();
                totalPousados++;
                somaTempoPouso += (t - a.getTempoEntrada());
                System.out.println("Pouso -> ID" + a.getId());
            } else {
                System.out.println("espera");
            }

            System.out.println();
            System.out.print("  Fila Pouso 1: ");
            filaPouso1.mostrar();
            System.out.println();
            System.out.print("  Fila Pouso 2: ");
            filaPouso2.mostrar();
            System.out.println();
            System.out.print("  Fila Decolagem 1: ");
            filaDecol1.mostrar();
            System.out.println();
            System.out.print("  Fila Decolagem 2: ");
            filaDecol2.mostrar();
            System.out.println();

            System.out.println();
            System.out.println("  Pousados: " + totalPousados + ",  Decolados: " + totalDecolados + ",  Emergencias: " + totalEmergencia);
            if (totalPousados > 0)
                System.out.printf("  Tempo medio espera pouso:  %.2f unidades de tempo \n", (double) somaTempoPouso / totalPousados);
            if (totalDecolados > 0)
                System.out.printf("  Tempo medio espera decolagem: %.2f unidades de tempo \n", (double) somaTempoDecol / totalDecolados);

            t++;
        }
    }
}
