public class ex3 {
    public static void main(String[]args){
        int tab[];
        int i;
        tab=new int[5];
        tab[0]=1;
        tab[1]=2;
        tab[2]=3;
        tab[3]=4;
        tab[4]=5;
        /*for(i=0;i<5;i++){
            System.out.println(tab[i]);
        }*/
        int max=tab[0],min=tab[0],s=0;
        for(int x: tab){
            System.out.println(x);
            if(x>max){
                max=x;
            }
            if(x<min){
                min=x;
            }
            s+=x;

        }
        System.out.println("max= "+max+"\nmin= "+min+"\nsomme= "+s);
    }
}
