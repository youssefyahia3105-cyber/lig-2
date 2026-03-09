

public class test {
    public static void main(String[] args) {
        FileService<String> f = new FileService<>();
        f.enfiler("bjhbk");
        f.enfiler("fghhg");
        f.afficher();

        FileService<Etudiant> f2 = new FileService<>();
        Etudiant e = new Etudiant("youssef", 20);
        f2.enfiler(e);
        f2.afficher();
    }
    
}
