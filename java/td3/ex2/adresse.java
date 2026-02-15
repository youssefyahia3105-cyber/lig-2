

public class adresse {
    private String rue;
    private String ville;
    private String codePostal;
    private String pays;

    public adresse(String rue, String ville, String codePostal, String pays){
        this.rue=rue;
        this.ville=ville;
        this.codePostal=codePostal;
        this.pays=pays;
    }
    
    public String getCodePostal() {
        return codePostal;
    }

    public String getPays() {
        return pays;
    }

    public String getRue() {
        return rue;
    }

    public String getVille() {
        return ville;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public void setRue(String rue) {
        this.rue = rue;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public void affiche(){
        System.out.println("ville: "+ville+"\nrue: "+rue+"\npays: "+pays+"\ncode postal: "+codePostal);
    }




}
