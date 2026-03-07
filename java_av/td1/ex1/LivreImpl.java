public class LivreImpl implements Livre {
    private String titre;
    private String auteur;
    private String numeroISBN;

    public LivreImpl(String titre, String auteur, String numeroISBN) {
        this.titre = titre;
        this.auteur = auteur;
        this.numeroISBN = numeroISBN;
    }

    @Override
    public String getTitre() {
        return titre;
    }

    @Override
    public String getAuteur() {
        return auteur;
    }

    @Override
    public String getNumeroISBN() {
        return numeroISBN;
    }
}