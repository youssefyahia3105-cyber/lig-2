

public class compte {
    private int solde ;
    private String titulaire;
    private static int nb=0;

    public compte(){nb+=1; }

    public void ouvrirCompte(String nom) {
        this.titulaire=nom;
    }

    public void deposerArgent( int somme ) {
        this.solde=somme;
    }

    public void transfererArgent(int somme, compte c ) {
        this.solde+=somme;
        c.solde-=somme;
    }
    public int getSolde( ) {
        return solde;
    }
    public void afficheCompte( ) {
        System.out.println("solde= "+solde+"\ntitulaire: "+titulaire);
    }

    public static void afficherNbComptes(){
        System.out.println("nombre de comptes= "+nb);
    }
    
}
