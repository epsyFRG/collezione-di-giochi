package entities;

public class GiocoDaTavolo extends Gioco {
    private int numeroGiocatori;
    private int durataPartitaMin;

    public GiocoDaTavolo(int id, String titolo, int anno, double prezzo, int numeroGiocatori, int durataPartitaMin) {
        super(id, titolo, anno, prezzo);
        this.numeroGiocatori = numeroGiocatori;
        this.durataPartitaMin = durataPartitaMin;
    }

    public int getNumeroGiocatori() {
        return numeroGiocatori;
    }

    public int getDurataPartitaMin() {
        return durataPartitaMin;
    }

    @Override
    public String toString() {
        return super.toString() + " [Gioco da Tavolo: " + numeroGiocatori + " giocatori, " + durataPartitaMin + " min]";
    }
}
