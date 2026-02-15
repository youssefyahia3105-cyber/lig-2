

public class rectangle {
    private float lar;
    private float lon;

    rectangle(float lar, float lon){
        this.lar=lar;
        this.lon=lon;
    }

    rectangle(){
        this.lar=5;
        this.lon=10;
    }

    public float getPerimetre(){
        return (this.lar+this.lon)*2;
    }

    public float getSurafce(){
        return this.lar*this.lon;
    }

    public void afficher(){
        System.out.println(this.lar+"\n"+this.lon+"\n"+getPerimetre()+"\n"+getSurafce());
    }

    public void modifierRectangle(float lon, float lar){
        this.lar=this.lar+lar;
        this.lon=this.lon+lon;
        afficher();
    }









}
