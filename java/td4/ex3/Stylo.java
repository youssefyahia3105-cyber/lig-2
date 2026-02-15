public class Stylo extends Article {
    private int couleur;

    public Stylo(int ref, String dsc, String mrq, double prx, int couleur){
        super(ref,dsc,mrq,prx);
        this.couleur=couleur;
    }
    
    @Override
    public String toString(){
        return super.toString()+"\ncouleur: "+couleur;
    }
}