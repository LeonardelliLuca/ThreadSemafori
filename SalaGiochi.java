package salagiochi;

// Classe principale: avvia la simulazione della sala giochi
public class SalaGiochi {

    public static void main(String[] args) {

        System.out.println("=== APERTURA SALA GIOCHI ===");
        System.out.println("Postazioni disponibili: 3");
        System.out.println("Ragazzi in arrivo: 5");
        System.out.println("----------------------------");

        // creo il semaforo con 3 postazioni disponibili
        Semaforo semaforo = new Semaforo(3);

        // creo un array di 5 ragazzi (Thread)
        Ragazzo[] ragazzi = new Ragazzo[5];
        for (int i = 0; i < ragazzi.length; i++) {
            ragazzi[i] = new Ragazzo(i + 1, semaforo);
        }

        // avvio i ragazzi uno alla volta con una piccola pausa
        for (int i = 0; i < ragazzi.length; i++) {
            ragazzi[i].start(); /* avvio del Thread */
            try {
                // i ragazzi arrivano uno ogni 800ms, non tutti insieme
                Thread.sleep(800);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        // aspetto che tutti i ragazzi abbiano finito prima di chiudere
        for (int i = 0; i < ragazzi.length; i++) {
            try {
                ragazzi[i].join(); // aspetto che il ragazzo i+1 finisca
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println("----------------------------");
        System.out.println("=== SALA CHIUSA: tutti i ragazzi sono andati a casa ===");
    }
}

