public class Lot {
    private Article[] articles;
    private int nb;

    public Lot(Article[] articles, int nb){
        this.nb=nb;
        this.articles=new Article[nb];
    }

    public Article getArticle(int i){
        if (i>=0 && i<nb){
            return articles[i];
        }
        return null;
    }

    public boolean ajouterArticle(Article a, int i){
        if (i>=0 && i<nb && articles[i]==null){
            articles[i]=a;
            return true;
        }
        return false;
    }

    public boolean supprimerArticle(Article a, int i){
        if (i>=0 && i<nb && articles[i]!=null){
            articles[i]=null;
            return true;
        }
        return false;
    }

    public double calculerFacture(){
        double s=0.0;
        for(int i=0;i<nb;i++){
            if(articles[i]!=null){
                s+=articles[i].getPrix();
            }
        }
        return s;
    }
    
}
