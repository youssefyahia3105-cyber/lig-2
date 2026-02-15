public class Poly {
    public static void main(String[] args) {
        A a=new A();
        B b=new B();
        a.affiche();
        b.affiche();
        a = b;
        a.affiche();
    }
}
