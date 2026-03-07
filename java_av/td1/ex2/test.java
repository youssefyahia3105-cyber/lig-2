

public class test {
    public static void main(String[] args) {
        Livreur l = new Livreur("hamadi", "123", 0, false);
        Livreur l2 = new Livreur("hmayda", "456", 0, false);
        GestionLivreurs G = new GestionLivreurs();
        G.ajouterLivreur(l);
        G.ajouterLivreur(l2);
        G.marquerDisponibilite("123", false);
        G.afficherInformationsLivreurs();
        G.enregistrerLivraison("123");
        G.afficherInformationsLivreurs();
    }
}
