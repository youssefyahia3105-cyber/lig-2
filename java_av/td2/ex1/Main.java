

public class Main {
    public static void main(String[] args) {
        Divers<Integer> diversint = new Divers<Integer>(1, 2);
        System.out.println(diversint.toString());
        diversint.setContenu1(10);
        System.out.println(diversint.toString());

        Divers<String> diversstr = new Divers<String>("hamadi", "hmayda");
        System.out.println(diversstr.toString());
    }
    
}
