package strategie;

public class Main {
    static void main(String[] args) {
        Commande cmd1 = new Commande();
        Commande cmd2 = new Commande();
        Commande cmd3 = new Commande();
        StrategieLivraison st1 = new LivraisonExpress();
        StrategieLivraison st2 = new LivraisonStandard();
        StrategieLivraison st3 = new LivraisonGratuit();

        cmd1.definierStrategie(st1);
        cmd2.definierStrategie(st2);
        cmd3.definierStrategie(st3);

        System.out.println("Commande 1 :"+cmd1.calculerFrais());
        System.out.println("Commande 2 :"+cmd2.calculerFrais());
        System.out.println("Commande 3 :"+cmd3.calculerFrais());


    }
}
