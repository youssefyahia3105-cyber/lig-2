

public class test {
    public static void main(String[] args) {
        personne p1=new personne("yahia", "youssef", 2005, "celibataire", "masculin");
        personne p2=new personne("sannena", "farouk", 2005, "celibataire", "masculin");  
        personne p3=new personne("yazidi", "adem", 2005, "celibataire", "masculin");
        personne p4=new personne("maalej", "saoussen", 2010, "celibataire", "feminin");        
        System.out.println(p1.afficheInfos());
        System.out.println(p2.afficheInfos());
        System.out.println(p3.afficheInfos());
        p3.marier(p4);
        System.out.println(p3.afficheInfos());
        System.out.println(p4.afficheInfos());
    }
}
