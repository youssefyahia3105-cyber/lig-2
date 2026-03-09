

public class Divers<T> {
    private T contenu1;
    private T contenu2;

    public Divers(T contenu1, T contenu2){
        this.contenu1=contenu1;
        this.contenu2=contenu2;
    }

    public T getContenu1(){
        return contenu1;
    }

    public T getContenu2(){
        return contenu2;
    }

    public void setContenu1(T contenu1){
        this.contenu1=contenu1;
    }

    public void setContenu2(T contenu2){
        this.contenu2=contenu2;
    }

    public String toString(){
        return "contenu1: "+contenu1+"\ncontenu2: "+contenu2;
    }
}
