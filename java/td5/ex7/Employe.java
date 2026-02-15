package java.td5.ex7;

public abstract class Employe implements ICalcul {
    private double primeTotale;

    public double getPrimeTotale() {
        return primeTotale;
    }

    public void setPrimeTotale(double primeTotale) {
        this.primeTotale = primeTotale;
    }
}
