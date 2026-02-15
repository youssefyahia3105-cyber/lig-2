public class Moto extends Bicyclette{
    private String energie;
    private int puissance;
    public Moto(double k, double v, double vm, String e,int p){
        super(k,v,vm);
        this.energie=e;
        this.puissance=p;
    }
    public void afficher(){
        super.afficher();
        System.out.println("Energie= "+energie+"Puissance= "+puissance);
    }
}
