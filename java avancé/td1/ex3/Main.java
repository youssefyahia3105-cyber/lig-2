public class Main {
    public static void main(String[] args) {

        // Création du compte
        CompteBancaire compte = new CompteBancaire(1, 1000);

        try {
            // Tentative de retrait
            compte.retirer(1200);
        }
        catch (Exception e) {
            // Gestion de l'erreur
            System.out.println("Erreur : " + e.getMessage());
        }

        System.out.println("Programme terminé.");
    }
}

