

import java.util.LinkedList;

public class FileService<T> implements IFile<T> {
    private LinkedList<T> file = new LinkedList<>();

    @Override
    public void enfiler(T t){
        file.addLast(t);
    }

    @Override
    public T defiler(){
        return file.removeFirst();
    }

    @Override
    public int taille(){
        return file.size();
    }

    @Override
    public boolean estVide(){
        return file.isEmpty();
    }

    @Override
    public void afficher(){
        for(T f : file){
            System.out.println(f);
        }
    }
    
}
