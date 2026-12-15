package Observer;

public class Main {
    static void main(String[] args) {
        PublicationNotes pubN = new PublicationNotes();
        Etudiant et1 = new Etudiant();
        Etudiant et2 = new Etudiant();
        Etudiant et3 = new Etudiant();
        pubN.ajouterObservateur(et1);
        pubN.ajouterObservateur(et2);
        pubN.ajouterObservateur(et3);
        pubN.publierNote("mohamed ",18);


    }
}
