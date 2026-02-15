
public class point2D {
    private double x;
    private double y;

    public point2D(double x, double y){
        this.x=x;
        this.y=y;
    }

    public point2D(){
        this.x=0;
        this.y=0;
    }

    public void affiche(){
        System.out.println("x= "+x+"\ny= "+y);
    }

    public double getX(){
        return x;
    }

    public double getY(){
        return y;
    }

    public void setX(double x){
        this.x=x;
    }

    public void setY(double y){
        this.y=y;
    }


}
