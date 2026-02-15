public class test {
    public static void main(String[] args) {
        Lot l=new Lot(null, 10);
        Stylo s1 =new Stylo(1, "stylo1", "bic", 5, 1);
        Stylo s2 =new Stylo(1, "stylo2", "bic", 5, 1);
        Stylo s3 =new Stylo(1, "stylo3", "bic", 5, 1);
        Stylo s4 =new Stylo(1, "stylo4", "bic", 5, 1);
        Stylo s5 =new Stylo(1, "stylo5", "bic", 5, 1);
        Stylo s6 =new Stylo(1, "stylo6", "bic", 5, 1);
        Stylo s7 =new Stylo(1, "stylo7", "bic", 5, 1);
        Ramette r1=new Ramette(1, "ramette1", "bic", 5, 10);
        Ramette r2=new Ramette(1, "ramette2", "bic", 5, 10);
        Ramette r3=new Ramette(1, "ramette3", "bic", 5, 10);
        l.ajouterArticle(s1, 0);
        l.ajouterArticle(s2, 1);
        l.ajouterArticle(s3, 2);
        l.ajouterArticle(s4, 3);
        l.ajouterArticle(s5, 4);
        l.ajouterArticle(s6, 5);
        l.ajouterArticle(s7, 6);
        l.ajouterArticle(r1, 7);
        l.ajouterArticle(r2, 8);
        l.ajouterArticle(r3, 9);
        for(int i=0;i<10;i++){
            System.out.println(l.getArticle(i).toString());
        }
        System.out.println(l.calculerFacture());
        l.supprimerArticle(r3, 0);
        System.out.println(l.calculerFacture());
        
        





    }




    
}
