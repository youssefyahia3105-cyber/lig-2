

public interface IFile<T> {
    void enfiler(T t); // ajoute un element à la fin de la file
    T defiler (); // enleve le premier element de la file
    int taille(); // retourne la taille de la file
    boolean estVide(); // retourne true si la file est vide, false sinon
    void afficher(); // affiche le contenu de la file
}
