import java.util.Scanner;

public class Giocatore extends Thread {
    String nome;
    int punteggio;
    GameManager gm;

    public Giocatore(String nome, GameManager gm) {
        this.nome = nome;
        this.gm = gm;
        this.punteggio = 0;
    }

    private void comunica() {
        System.out.println("Sono il giocatore " + nome + " e ho iniziato il gioco con il punteggio: " + punteggio);
        System.out.println(this);
    }

    // Adesso riceve lo Scanner come parametro, non lo crea da zero ogni volta
    private void gioca(Scanner scanner) {
        System.out.println("Giocatore " + nome + " inserisci un numero: ");
        Integer input = Integer.parseInt(scanner.nextLine());

        if (gm.verifica(input)) {
            System.out.println("Il giocatore " + nome + " ha indovinato!");
            punteggio++;
        } else{
            System.out.println("Il giocatore " + nome + " non  ha indovinato!");
        }
    }

    @Override
    public void run() {
        comunica();

        // 🔹 Apri lo scanner UNA SOLA VOLTA
        try (Scanner scanner = new Scanner(System.in)) {

            // 🔁 Tre turni di gioco
            for (int i = 1; i <= 3; i++) {
                System.out.println("\n--- Turno " + i + " di " + nome + " ---");
                gioca(scanner);
            }

            // 🔚 Mostra punteggio finale
            System.out.println("Giocatore " + nome + " ha terminato con punteggio: " + punteggio);

        } catch (Exception e) {
            System.out.println("Errore durante il gioco: " + e.getMessage());
        }
    }
}
