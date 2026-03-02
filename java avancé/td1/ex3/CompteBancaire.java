public class CompteBancaire {

    private int numero;
    private double solde;

    // Constructeur
    public CompteBancaire(int numero, double solde) {
        this.numero = numero;
        this.solde = solde;
    }

    // Méthode retirer
    public void retirer(double montant) throws Exception {

        if (montant <= 0) {
            throw new Exception("Le montant doit être supérieur à 0.");
        }

        if (montant > solde) {
            throw new Exception("Solde insuffisant.");
        }

        solde -= montant;
        System.out.println("Retrait effectué. Nouveau solde : " + solde);
    }
}