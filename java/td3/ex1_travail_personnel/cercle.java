
import java.awt.Color;

public class cercle {
    point2D centre;
    double rayon;
    java.awt.Color couleur;

    public cercle(){
        centre = new point2D();
        rayon=2.0;
        couleur = Color.RED;
    }

    public cercle(double rayon, Color couleur){
        centre = new point2D();
        this.rayon=rayon;
        this.couleur = couleur;
    }

    public cercle(double rayon, Color couleur, point2D centre){
        this.centre = centre;
        this.rayon=rayon;
        this.couleur = couleur;
    }

    public void move(double x, double y){
        this.centre.setX(this.centre.getX()+x);
        this.centre.setY(this.centre.getY()+y);
    }

    public void afficher(){
        System.out.println("centre= ("+this.centre.getX()+","+this.centre.getY()+")\nrayon= "+this.rayon+"\ncouleur= "+this.couleur);
    }





}
