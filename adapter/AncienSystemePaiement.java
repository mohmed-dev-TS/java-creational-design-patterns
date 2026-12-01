package adapter;

public class AncienSystemePaiement {
    private double solde ;
    public boolean effecteurPaiment (double somme){
        return  true;
    }
    public double verifierSolde (){
        return solde;
    }
}
