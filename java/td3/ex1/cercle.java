package ex1;
import java.awt.Color;
public class cercle{
    private point2D centre;
    private java.awt.Color couleur;
    private double rayon;
    public cercle(){
        this.rayon=2.0;
        this.couleur=Color.RED;
        this.centre=new point2D();

    }
    public cercle(Color c, double r){
        this.rayon=r;
        this.couleur=c;
        this.centre=new point2D();

    }
    public void move(double x, double y){
        this.centre.setX(this.centre.getX()+x);
        this.centre.sety(this.centre.getY()+y);
    }






}
