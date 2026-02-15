import java.awt.Color;

public class ex1 {
    public static void main(String[] args){
        point2D p= new point2D(3,2);
        cercle c1 = new cercle();
        cercle c2 = new cercle(5,Color.GREEN);
        cercle c3 = new cercle(10, Color.BLUE, p);
        
        c1.afficher();
        c2.afficher();
        c3.afficher();
        c2.move(2, 7);
        c2.afficher();
    }
    
}
