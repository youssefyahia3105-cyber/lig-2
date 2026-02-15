public class PointNom extends Point{
    private String nom;

    public PointNom(int x, int y, String nom){
        super(x,y);
        this.nom=nom;
    }

    public void affCoordNom(){
        super.affCoord();
        System.out.println("Nom: "+nom);
    }



    
}