package entities;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Collezione {
    private List<Gioco> giochi = new ArrayList<>();

    public void aggiungiGioco(Gioco gioco) throws IllegalArgumentException {
        if (giochi.stream().anyMatch(g -> g.getId() == gioco.getId())) {
            throw new IllegalArgumentException("Errore: ID già presente.");
        }
        giochi.add(gioco);
    }

    public Optional<Gioco> ricercaPerId(int id) {
        return giochi.stream().filter(g -> g.getId() == id).findFirst();
    }

    public List<Gioco> ricercaPerPrezzo(double prezzoMax) {
        return giochi.stream()
                .filter(g -> g.getPrezzo() <= prezzoMax)
                .collect(Collectors.toList());
    }

    public List<GiocoDaTavolo> ricercaPerNumeroGiocatori(int numGiocatori) {
        return giochi.stream()
                .filter(g -> g instanceof GiocoDaTavolo)
                .map(g -> (GiocoDaTavolo) g)
                .filter(g -> g.getNumeroGiocatori() == numGiocatori)
                .collect(Collectors.toList());
    }

    public boolean rimuoviPerId(int id) {
        return giochi.removeIf(g -> g.getId() == id);
    }

    public boolean aggiornaGioco(int id, Gioco nuovoGioco) {
        for (int i = 0; i < giochi.size(); i++) {
            if (giochi.get(i).getId() == id) {
                giochi.set(i, nuovoGioco);
                return true;
            }
        }
        return false;
    }

    public void statistiche() {
        long numVideogiochi = giochi.stream().filter(g -> g instanceof Videogioco).count();
        long numGiochiTavolo = giochi.stream().filter(g -> g instanceof GiocoDaTavolo).count();
        Optional<Gioco> maxPrezzo = giochi.stream()
                .max(Comparator.comparingDouble(Gioco::getPrezzo));
        double mediaPrezzi = giochi.stream()
                .collect(Collectors.averagingDouble(Gioco::getPrezzo));

        System.out.println("Numero Videogiochi: " + numVideogiochi);
        System.out.println("Numero Giochi da Tavolo: " + numGiochiTavolo);
        maxPrezzo.ifPresent(g -> System.out.println("Gioco più costoso: " + g));
        System.out.println("Prezzo medio: " + mediaPrezzi);
    }

    public void mostraTutti() {
        giochi.forEach(System.out::println);
    }
}
