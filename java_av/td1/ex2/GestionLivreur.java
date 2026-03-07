

public interface GestionLivreur{
    void ajouterLivreur(Livreur l);
    Livreur rechercherLivreur(String matricule);
    void marquerDisponibilite(String matricule, boolean disponible);
    void enregistrerLivraison(String matricule);




}