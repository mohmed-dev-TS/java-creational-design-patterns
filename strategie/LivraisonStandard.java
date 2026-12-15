package strategie;

public class LivraisonStandard implements  StrategieLivraison {

    @Override
    public double calculerFrais(double distance) {
        return 10;
    }
  }
