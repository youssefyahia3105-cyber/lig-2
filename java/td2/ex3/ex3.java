

public class ex3 {
    public static void main(String[] args) {
        rectangle r1 = new rectangle(3,5);
        rectangle r2 = new rectangle();
        r1.afficher();
        System.out.println("-----------------------------------");
        r2.afficher();
        System.out.println("-----------------------------------");
        r1.modifierRectangle(5, 5);
    }
}
