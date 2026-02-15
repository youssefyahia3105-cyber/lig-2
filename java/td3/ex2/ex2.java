

public class ex2 {
    public static void main(String[] args) {
        adresse a = new adresse("houdaibeya", "ariana", "7050", "tunisie");
        Personne p = new Personne("yahia","youssef", a, 20);
        p.presenteToi();
        p.anniversaire();
        p.presenteToi();
    }
}
