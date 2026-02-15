public abstract class DeuxRoues {
    double kilometrage;
    double maVitesse=0.0;
    public boolean enMarche(){
        if(maVitesse!=0)
            return true;
        else
            return false;
    }
    public double getKilometrage(){
        return this.kilometrage;
    }
    public abstract void afficher();
}
