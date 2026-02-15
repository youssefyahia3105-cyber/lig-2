import java.util.Scanner;

public class ex6 {
    public static void main(String[]args){
        System.out.println("saisir nombre de lignes: ");
        Scanner src=new Scanner(System.in);
        int l=src.nextInt();
        int x=1;
        String ch, esp, s;
        while (l>0) {
            ch="";
            esp="";
            s="";
            for (int i = 1; i < l; i++) {
                esp+=" ";
            }
            for (int i = 0; i < x; i++) {
                ch+="*";
            }
            s=esp+ch;
            System.out.println(s);
            x+=2;
            l--;
        }


    }      
}   
