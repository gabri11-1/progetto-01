import java.util.Random;

// Classe che gestisce la logica del gioco (i numeri da indovinare)
public class GameManager {
    int numeri[] = new int[3]; // Array che contiene i numeri casuali da indovinare

    // Costruttore: genera 3 numeri casuali tra 0 e 9
    public GameManager() {
        Random random = new Random();
        for (int i = 0; i < numeri.length; i++) {
            numeri[i] = random.nextInt(10);
            System.out.println(numeri[i]); // Li mostra a video (debug)
        }
    }

    // Metodo che verifica se il numero inserito dal giocatore è corretto
    public boolean verifica(int num) {
        for (int n : numeri) {
            if (n == num) {
                return true; // Il numero è tra quelli generati
            }
        }
        return false; // Nessuna corrispondenza
    }
}
