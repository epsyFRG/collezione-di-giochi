package emilianomassari;

import entities.*;

import java.util.List;
import java.util.Scanner;

public class Application {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Collezione collezione = new Collezione();
        boolean running = true;
        // menù principale
        while (running) {
            System.out.println("\n- COLLEZIONE DI GIOCHI -");
            System.out.println("1. Aggiungi Videogioco");
            System.out.println("2. Aggiungi Gioco da Tavolo");
            System.out.println("3. Mostra tutti i giochi");
            System.out.println("4. Ricerca per ID");
            System.out.println("5. Ricerca per prezzo");
            System.out.println("6. Ricerca per numero di giocatori");
            System.out.println("7. Rimuovi per ID");
            System.out.println("8. Aggiorna gioco");
            System.out.println("9. Statistiche collezione");
            System.out.println("0. Esci");
            System.out.print("Scelta: ");

            int scelta = -1;
            try {
                scelta = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Inserisci un numero valido!");
                continue;
            }
            // switch per le selezioni nel menù
            switch (scelta) {
                case 1 -> {
                    try {
                        System.out.print("ID: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.print("Titolo: ");
                        String titolo = scanner.nextLine();
                        System.out.print("Anno: ");
                        int anno = Integer.parseInt(scanner.nextLine());
                        System.out.print("Prezzo: ");
                        double prezzo = Double.parseDouble(scanner.nextLine());
                        System.out.print("Piattaforma: ");
                        String piattaforma = scanner.nextLine();
                        System.out.print("Durata in ore: ");
                        int durata = Integer.parseInt(scanner.nextLine());
                        System.out.print("Genere (RPG, FPS, SPORT, AVVENTURA, STRATEGIA, PLATFORM, PICCHIADURO, ROGUELIKE, METROIDVANIA, MOBA): ");
                        Genere genere = Genere.valueOf(scanner.nextLine().toUpperCase());

                        collezione.aggiungiGioco(new Videogioco(id, titolo, anno, prezzo, piattaforma, durata, genere));
                        System.out.println("Videogioco aggiunto");
                    } catch (Exception e) {
                        System.out.println("Errore: " + e.getMessage());
                    }
                }
                case 2 -> {
                    try {
                        System.out.print("ID: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.print("Titolo: ");
                        String titolo = scanner.nextLine();
                        System.out.print("Anno: ");
                        int anno = Integer.parseInt(scanner.nextLine());
                        System.out.print("Prezzo: ");
                        double prezzo = Double.parseDouble(scanner.nextLine());
                        System.out.print("Numero giocatori (da 2 a 10): ");
                        int num = Integer.parseInt(scanner.nextLine());
                        System.out.print("Durata partita (in minuti): ");
                        int durata = Integer.parseInt(scanner.nextLine());

                        if (num < 2 || num > 10) throw new IllegalArgumentException("Puoi scegliere solo da 2 a 10");
                        collezione.aggiungiGioco(new GiocoDaTavolo(id, titolo, anno, prezzo, num, durata));
                        System.out.println("Gioco da tavolo aggiunto!");
                    } catch (Exception e) {
                        System.out.println("Errore: " + e.getMessage());
                    }
                }
                case 3 -> collezione.mostraTutti();
                case 4 -> {
                    System.out.print("Inserisci ID da cercare: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    String risultato = collezione.ricercaPerId(id)
                            .map(Gioco::toString)
                            .orElse("Gioco non trovato");
                    System.out.println(risultato);
                }

                case 5 -> {
                    System.out.print("Prezzo massimo: ");
                    double prezzo = Double.parseDouble(scanner.nextLine());
                    List<Gioco> risultati = collezione.ricercaPerPrezzo(prezzo);
                    if (risultati.isEmpty()) System.out.println("Nessun gioco trovato");
                    else risultati.forEach(System.out::println);
                }
                case 6 -> {
                    System.out.print("Numero giocatori: ");
                    int num = Integer.parseInt(scanner.nextLine());
                    List<GiocoDaTavolo> risultati = collezione.ricercaPerNumeroGiocatori(num);
                    if (risultati.isEmpty()) System.out.println("Nessun gioco da tavolo trovato");
                    else risultati.forEach(System.out::println);
                }
                case 7 -> {
                    System.out.print("ID da rimuovere: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    if (collezione.rimuoviPerId(id)) System.out.println("Gioco rimosso");
                    else System.out.println("ID non trovato");
                }
                case 8 -> {
                    try {
                        System.out.print("ID da aggiornare: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.print("Nuovo titolo: ");
                        String titolo = scanner.nextLine();
                        System.out.print("Anno: ");
                        int anno = Integer.parseInt(scanner.nextLine());
                        System.out.print("Prezzo: ");
                        double prezzo = Double.parseDouble(scanner.nextLine());

                        System.out.print("Tipo di gioco (1=Videogioco, 2=Gioco da Tavolo): ");
                        int tipo = Integer.parseInt(scanner.nextLine());
                        Gioco nuovoGioco;
                        if (tipo == 1) {
                            System.out.print("Piattaforma: ");
                            String piattaforma = scanner.nextLine();
                            System.out.print("Durata ore: ");
                            int durata = Integer.parseInt(scanner.nextLine());
                            System.out.print("Genere: ");
                            Genere genere = Genere.valueOf(scanner.nextLine().toUpperCase());
                            nuovoGioco = new Videogioco(id, titolo, anno, prezzo, piattaforma, durata, genere);
                        } else {
                            System.out.print("Numero giocatori: ");
                            int num = Integer.parseInt(scanner.nextLine());
                            System.out.print("Durata partita: ");
                            int durata = Integer.parseInt(scanner.nextLine());
                            nuovoGioco = new GiocoDaTavolo(id, titolo, anno, prezzo, num, durata);
                        }

                        if (collezione.aggiornaGioco(id, nuovoGioco)) System.out.println("Gioco aggiornato");
                        else System.out.println("ID non trovato");
                    } catch (Exception e) {
                        System.out.println("Errore: " + e.getMessage());
                    }
                }
                case 9 -> collezione.statistiche();
                case 0 -> {
                    running = false;
                    System.out.println("Programma terminato");
                }
                default -> System.out.println("Scelta non valida");
            }
            // fine switch
        }
        scanner.close();
    }
}
