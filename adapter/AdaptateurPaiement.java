package adapter;

public class AdaptateurPaiement {

    private AncienSystemePaiement ancienSysteme ;

    public  AdaptateurPaiement (AncienSystemePaiement a){
        this.ancienSysteme = new AncienSystemePaiement();
    }
    public boolean payer(double montant) {
        return  ancienSysteme.effecteurPaiment(12);
    }

}
