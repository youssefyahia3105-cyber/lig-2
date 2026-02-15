public class Article {
    private int ref;
    private String dsc;
    private String mrq;
    private double prx;

    public Article(int ref, String dsc, String mrq, double prx){
        this.ref=ref;
        this.dsc=dsc;
        this.mrq=mrq;
        this.prx=prx;
    }

    public double getPrix(){
        return prx;
    }

    public String toString(){
        return "reference: "+ref+"\ndescriptif: "+dsc+"\nmarque: "+mrq+"\nprix: "+prx;
    }

    
}
