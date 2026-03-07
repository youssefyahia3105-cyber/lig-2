import java.util.List;
public interface Bibliotheque{
    void ajouterLivre(Livre livre);
    Livre rechercheLivreParTitre(String titre);
    List<Livre> rechercheLivresParAuteur(String auteur);

}