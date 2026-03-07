

public class Livreur {
    private String nom;
    private String matricule;
    private int nombreLivraison;
    private boolean disponible;

    public Livreur(String nom, String matricule, int nombreLivraison, boolean disponible){
        this.nom=nom;
        this.matricule=matricule;
        this.nombreLivraison=nombreLivraison;
        this.disponible=disponible;
        
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public void setNombreLivraison(int nombreLivraison) {
        this.nombreLivraison = nombreLivraison;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String getNom() {
        return nom;
    }

    public String getMatricule() {
        return matricule;
    }

    public int getNombreLivraison() {
        return nombreLivraison;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void effectuerLivraison(){
        this.nombreLivraison++;
    }
    
}
