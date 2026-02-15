

public class Personne {
    String nom;
    String prenom;
    int age;
    adresse a;
    public Personne(String nom) {
        this.nom=nom;
    }
    public Personne(String prenom, int age) {
        this.age=age;
        this.prenom=prenom;
    }
    public Personne(String nom, String prenom, adresse a, int age) {
        this.age=age;
        this.prenom=prenom;
        this.nom=nom;
        this.a=a;
    }

    public String getNom(){
        return nom;
    }

    public String getPrenom(){
        return prenom;
    }

    public int getAge(){
        return age;
    }

    public adresse getAdresse(){
        return a;
    }

    public void setAdresse(adresse a){
        this.a=a;
    }

    public void setNom(String nom){
        this.nom=nom;
    }

    public void setPrenom(String prenom){
        this.prenom=prenom;
    }

    public void setAge(int age){
        this.age=age;
    }

    public void anniversaire(){
        age+=1;
    }

    public void presenteToi(){
        System.out.println("Je m'appelle "+prenom+" "+nom+"\nJ’ai "+age+" ans.");
        System.out.println("J'habite à :");
        a.affiche();
    }


}
