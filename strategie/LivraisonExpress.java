package strategie;

public class LivraisonExpress implements StrategieLivraison{
    @Override
    public double calculerFrais(double distance) {
        return 30;
    }
}
