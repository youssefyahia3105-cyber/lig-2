import java.util.ArrayList;
import java.util.List;

public class GestionBibliotheque {

    public static void main(String[] args) {
        Bibliotheque bibliotheque = new BibliothequeImpl();

        bibliotheque.ajouterLivre(new LivreImpl(
                "Le Petit Prince",
                "Antoine de Saint-Exupéry",
                "1111"));

        bibliotheque.ajouterLivre(new LivreImpl(
                "L'Étranger",
                "Albert Camus",
                "2222"));

        bibliotheque.ajouterLivre(new LivreImpl(
                "La Peste",
                "Albert Camus",
                "3333"));

        bibliotheque.ajouterLivre(new LivreImpl(
                "1984",
                "George Orwell",
                "4444"));
        System.out.println(bibliotheque.rechercheLivreParTitre("Le Petit Prince").getTitre());
        List<Livre> res = bibliotheque.rechercheLivresParAuteur("Albert Camus");
        if (res.isEmpty()) {
            System.out.println("Aucun livre trouvé.");
        }
        else{
            for(Livre livre : res){
                System.out.println(livre.getTitre());
            }
        }
    }
}
