package entities;

public class Videogioco extends Gioco {
    private String piattaforma;
    private int durataOre;
    private Genere genere;

    public Videogioco(int id, String titolo, int anno, double prezzo, String piattaforma, int durataOre, Genere genere) {
        super(id, titolo, anno, prezzo);
        this.piattaforma = piattaforma;
        this.durataOre = durataOre;
        this.genere = genere;
    }

    public String getPiattaforma() {
        return piattaforma;
    }

    public int getDurataOre() {
        return durataOre;
    }

    public Genere getGenere() {
        return genere;
    }

    @Override
    public String toString() {
        return super.toString() + " [Videogioco: " + piattaforma + ", " + durataOre + "h, " + genere + "]";
    }
}
