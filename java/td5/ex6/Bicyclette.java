public class Bicyclette extends DeuxRoues implements LesMobiles {
    private final double vitesseMax;
    public Bicyclette(double kilometrage, double maVitesse, double vitesseMax){
        super.kilometrage=kilometrage;
        super.maVitesse=maVitesse;
        this.vitesseMax=vitesseMax;
    }
    public void avancer(double d){
        super.kilometrage+=d;
    }
    public void reculer(double d){
        super.kilometrage-=d;
    }
    public void accelerer(double v){
        if(v>vitesseMax)
            super.maVitesse=vitesseMax;
        else
            super.maVitesse=v;
    }
    public void afficher(){
        System.out.println("kilometrage= "+super.kilometrage+"vitesse= "+super.maVitesse+"vitesse max= "+this.vitesseMax);
    }
    
}
