

import java.util.HashMap;
import java.util.Map;

public class GestionLivreurs implements GestionLivreur {
    Map<String, Livreur> stock = new HashMap<String, Livreur>();

    @Override
    public void ajouterLivreur(Livreur l){
        stock.put(l.getMatricule(),l);
    }

    @Override
    public Livreur rechercherLivreur(String matricule){
        return stock.get(matricule);
    }

    @Override
    public void marquerDisponibilite(String matricule, boolean disponible){
        stock.get(matricule).setDisponible(disponible);
    }

    @Override
    public void enregistrerLivraison(String matricule){
        stock.get(matricule).effectuerLivraison();
    }

    public void afficherInformationsLivreurs(){
        for(String key : stock.keySet()){
            System.out.println("matricule: "+stock.get(key).getMatricule()+" nom: "+stock.get(key).getNom()+" nombre de livraisons: "+stock.get(key).getNombreLivraison());
        }
    }

}
