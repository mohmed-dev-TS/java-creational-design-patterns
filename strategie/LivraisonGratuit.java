package strategie;

public class LivraisonGratuit implements StrategieLivraison{
    @Override
    public double calculerFrais(double distance) {
        return 0;
    }
}
