package salagiochi;

// Gestisce le postazioni disponibili nella sala giochi
public class Semaforo {

    private int postiLiberi; // numero di postazioni libere
    private int totale;      // totale postazioni (usato solo per stampa)

    // Costruttore: decidiamo quante postazioni ci sono
    public Semaforo(int posti) {
        this.postiLiberi = posti;
        this.totale = posti;
    }

    // Un ragazzo vuole entrare: se non ci sono posti, aspetta
    public synchronized void entra() throws Exception {
        while (postiLiberi == 0) {
            // nessun posto libero, il ragazzo aspetta fuori
            wait();
        }
        // c'e' un posto: il ragazzo entra e il posto si occupa
        postiLiberi--;
    }

    // Un ragazzo esce: libera il posto e avvisa chi aspetta
    public synchronized void esci() {
        postiLiberi++;
        // avvisa tutti i ragazzi in attesa che si e' liberato un posto
        notifyAll();
    }

    // Restituisce il numero di posti liberi (per stamparli a video)
    public synchronized int getPostiLiberi() {
        return postiLiberi;
    }

    // Restituisce il totale delle postazioni
    public int getTotale() {
        return totale;
    }
}





