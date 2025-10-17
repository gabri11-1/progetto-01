// Classe principale del programma: contiene il metodo main
public class Giocanumeri {
    public static void main(String[] args) throws Exception {
        System.out.println("Inizia Gioco");

        // Crea un gestore di gioco che genera i numeri casuali
        GameManager gm = new GameManager();

        // Crea un giocatore associato al GameManager
        Giocatore g1 = new Giocatore("Mario", gm);

        // Puoi creare altri giocatori se vuoi (es. "Bros")
        // Giocatore g2 = new Giocatore("Bros", gm);

        // Avvia il thread del giocatore
        g1.start();

        // g2.start(); // Avvia anche il secondo giocatore (commentato)

        // Attende che il thread del giocatore termini prima di proseguire
        g1.join();

        // g2.join(); // Attendere anche il secondo giocatore (se attivo)

        System.out.println("Fine Gioco");
    }
}
