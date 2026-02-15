public class Ramette extends Article{
     private int grammage;

    public Ramette(int ref, String dsc, String mrq, double prx, int grammage){
        super(ref, dsc, mrq, prx);
        this.grammage=grammage;
    }

    @Override
    public String toString(){
        return super.toString()+"\rgrammage: "+grammage;
    }







}
