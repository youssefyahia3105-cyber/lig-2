public class ex3 {
    public static void main(String[] args) {
        compte c1=new compte();
        compte c2=new compte();
        c1.ouvrirCompte("youssef");
        c1.deposerArgent(100);
        c2.deposerArgent(100);
        c1.transfererArgent(50, c2);
        c1.afficheCompte();
        c2.afficheCompte();
        compte.afficherNbComptes();

    }
}
