package builder;

public class ConstructeurBureautique extends  ConstructeurOrdinateur{

    @Override
    public Ordinateur construire() {
        this.ordinateur = new Ordinateur();
        return this.ordinateur;
    }
}
