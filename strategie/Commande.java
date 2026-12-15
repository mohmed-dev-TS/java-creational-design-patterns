package strategie;

public class Commande {
    int numero ;
    double montant , distance ;
    StrategieLivraison startegie;
    public void definierStrategie (StrategieLivraison s){
        this.startegie = s;
    }
    public double calculerFrais(){
        return startegie.calculerFrais(this.distance);
    }
    public double calculerTotal(){
        return this.montant ;
    }
}
