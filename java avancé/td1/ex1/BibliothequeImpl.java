import java.util.ArrayList;
import java.util.List;

public class BibliothequeImpl implements Bibliotheque{
    private List<Livre> livres;

    public BibliothequeImpl() {
        this.livres = new ArrayList<>();
    }
    @Override
    public void ajouterLivre(Livre livre){
        livres.add(livre);
    }
    @Override
    public Livre rechercheLivreParTitre(String titre){
        Livre val = null;
        for(Livre livre : livres){
            if (livre.getTitre().equals(titre)){
                val=livre;
            }
        }
        return val;
    }
    @Override
    public List<Livre> rechercheLivresParAuteur(String auteur){
        List<Livre> rech = new ArrayList<>();
        for(Livre livre : livres){
            if(livre.getAuteur().equals(auteur)){
                rech.add(livre);
            }
        }
        return rech;
    }
}
