package entities;

public abstract class Gioco {
    private int id;
    private String titolo;
    private int anno;
    private double prezzo;

    public Gioco(int id, String titolo, int anno, double prezzo) {
        this.id = id;
        this.titolo = titolo;
        this.anno = anno;
        this.prezzo = prezzo;
    }

    public int getId() {
        return id;
    }

    public String getTitolo() {
        return titolo;
    }

    public int getAnno() {
        return anno;
    }

    public double getPrezzo() {
        return prezzo;
    }

    @Override
    public String toString() {
        return id + " - " + titolo + " (" + anno + ") - €" + prezzo;
    }
}
