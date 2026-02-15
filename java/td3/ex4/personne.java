

public class personne {
    private String nom;
    private String prenom;
    private int adn;
    private String ec;
    private personne conjoint;
    private String type;

    public personne(String nom, String prenom, int adn, String ec, String type){
        this.nom=nom;
        this.prenom=prenom;
        this.adn=adn;
        this.ec=ec;
        this.type=type;
    }

    public String afficheInfos(){
        String ch;

        if (type=="masculin"){
            ch="M. "+nom+" "+prenom+" est né en "+adn+", il est "+ec;
        }
        /*if (type=="feminin" && ec=="mariée"){
            ch="M. "+nom+" "+prenom+" est né en "+adn+", il est "+ec;
        }*/
        else{
            ch="M. "+nom+" "+prenom+" est né en "+adn+", elle est "+ec;
        }
        
        return ch;
    }

    public int age(){
        return 2025-adn;
    }

    public void marier(personne p){
        ec="marié";
        p.ec="marié";
    }
}
