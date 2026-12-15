package Observer;

public class Etudiant implements Observateur{
    @Override
    public void actualiser(String message) {
        System.out.println(message);
    }
}
