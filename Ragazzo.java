package salagiochi;

// Ogni ragazzo e' un Thread indipendente
public class Ragazzo extends Thread {

    private int id;           // numero del ragazzo (1, 2, 3...)
    private Semaforo semaforo; // riferimento alle postazioni condivise

    // Costruttore semplice
    public Ragazzo(int id, Semaforo semaforo) {
        this.id = id;
        this.semaforo = semaforo;
    }

    public void run() {
        try {
            // il ragazzo arriva fuori dalla sala
            System.out.println("Ragazzo " + id + " e' arrivato fuori dalla sala...");

            // prova ad entrare (aspetta se la sala e' piena)
            semaforo.entra();

            // ce l'ha fatta: e' dentro!
            System.out.println("Ragazzo " + id + " e' entrato.        [Posti liberi: "
                    + semaforo.getPostiLiberi() + "/" + semaforo.getTotale() + "]");

            // gioca per un tempo casuale tra 2 e 5 secondi
            int tempoGioco = 2000 + (int)(Math.random() * 3000);
            System.out.println("Ragazzo " + id + " sta giocando per " + (tempoGioco / 1000) + " secondi...");
            Thread.sleep(tempoGioco);

            // ha finito di giocare, esce e libera il posto
            semaforo.esci();
            System.out.println("Ragazzo " + id + " ha finito di giocare. [Posti liberi: "
                    + semaforo.getPostiLiberi() + "/" + semaforo.getTotale() + "]");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}


